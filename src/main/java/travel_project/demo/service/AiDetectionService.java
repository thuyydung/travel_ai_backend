package travel_project.demo.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;
import travel_project.demo.dto.response.AiDetectionResponse;

import javax.imageio.ImageIO;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.text.Normalizer;
import java.util.*;
import java.util.regex.Pattern;

@Service
public class AiDetectionService {

    @Value("${google.vision.api.key}")
    private String apiKey;

    private final RestTemplate restTemplate;
    private final ObjectMapper mapper = new ObjectMapper();

    private static final List<String> IGNORED_KEYWORDS = List.of(
            "starbucks", "coffee", "cafe", "restaurant", "hotel", "bar",
            "lounge", "shop", "store", "resort", "spa", "pub", "bank", "atm"
    );

    public AiDetectionService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public AiDetectionResponse detectLandmark(MultipartFile file) {
        try {
            System.out.println(">>> [DEBUG] Ten file: " + file.getOriginalFilename());

            if (file.isEmpty()) {
                throw new IllegalArgumentException("File gui len bi rong!");
            }

            // 1. Resize va nen anh xuong Max 1024px
            BufferedImage originalImage = ImageIO.read(file.getInputStream());
            if (originalImage == null) {
                throw new IllegalArgumentException("Khong the doc dinh dang anh!");
            }

            byte[] imageBytes = resizeAndCompressImage(originalImage, 1024);
            String base64Content = Base64.getEncoder().encodeToString(imageBytes);

            // 2. KET HOP CAP DOI: Vua quet LANDMARK_DETECTION vua quet WEB_DETECTION
            Map<String, Object> imageObject = Map.of("content", base64Content);

            List<Map<String, Object>> features = List.of(
                    Map.of("type", "LANDMARK_DETECTION", "maxResults", 5),
                    Map.of("type", "WEB_DETECTION", "maxResults", 5)
            );

            Map<String, Object> requestItem = Map.of("image", imageObject, "features", features);
            Map<String, Object> requestBody = Map.of("requests", List.of(requestItem));

            // 3. Gui request toi Google API (Khai bao httpEntity duy nhat)
            String url = "https://vision.googleapis.com/v1/images:annotate?key=" + apiKey;
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            HttpEntity<Map<String, Object>> httpEntity = new HttpEntity<>(requestBody, headers);
            ResponseEntity<String> response = restTemplate.postForEntity(url, httpEntity, String.class);

            System.out.println(">>> [DEBUG] Response tu Google Vision API:\n" + response.getBody());

            JsonNode root = mapper.readTree(response.getBody());
            JsonNode responses = root.path("responses");

            if (responses.isArray() && responses.size() > 0) {
                JsonNode firstResponse = responses.get(0);

                // TRUONG HOP 1: Tim thay theo LANDMARK_DETECTION (Dia danh co dinh)
                JsonNode landmarkAnnotations = firstResponse.path("landmarkAnnotations");
                if (landmarkAnnotations.isArray() && landmarkAnnotations.size() > 0) {

                    JsonNode selectedLandmark = null;
                    for (JsonNode landmarkNode : landmarkAnnotations) {
                        String nameLower = landmarkNode.path("description").asText().toLowerCase();
                        boolean isIgnored = IGNORED_KEYWORDS.stream().anyMatch(nameLower::contains);
                        if (!isIgnored) {
                            selectedLandmark = landmarkNode;
                            break;
                        }
                    }

                    if (selectedLandmark == null) {
                        selectedLandmark = landmarkAnnotations.get(0);
                    }

                    String rawName = selectedLandmark.path("description").asText();
                    double score = selectedLandmark.path("score").asDouble();
                    int confidence = (int) Math.round(score * 100);

                    String coords = "Chưa rõ tọa độ";
                    JsonNode locations = selectedLandmark.path("locations");
                    if (locations.isArray() && locations.size() > 0) {
                        JsonNode latLng = locations.get(0).path("latLng");
                        coords = String.format("%.4f° N, %.4f° E", latLng.path("latitude").asDouble(), latLng.path("longitude").asDouble());
                    }

                    return buildResponse(rawName, coords, confidence);
                }

                // TRUONG HOP 2: Neu Landmark rong -> Dung WEB_DETECTION (Vinh Ha Long, bien, nui...)
                JsonNode webDetection = firstResponse.path("webDetection");
                JsonNode bestGuess = webDetection.path("bestGuessLabels");

                if (bestGuess.isArray() && bestGuess.size() > 0) {
                    String detectedName = bestGuess.get(0).path("label").asText();

                    if (!detectedName.isEmpty()) {
                        detectedName = Character.toUpperCase(detectedName.charAt(0)) + detectedName.substring(1);

                        List<String> tags = new ArrayList<>();
                        JsonNode webEntities = webDetection.path("webEntities");
                        if (webEntities.isArray()) {
                            for (JsonNode webEntityItem : webEntities) {
                                if (webEntityItem.has("description")) {
                                    tags.add(webEntityItem.get("description").asText());
                                    if (tags.size() >= 5) break;
                                }
                            }
                        }

                        return AiDetectionResponse.builder()
                                .location(detectedName)
                                .slug(toSlug(detectedName))
                                .coords("Xác định qua Web Search")
                                .description("Địa danh/Hình ảnh " + detectedName + " được phân tích và nhận diện chính xác từ dữ liệu Google Search.")
                                .confidence(92.0)
                                .tags(tags.isEmpty() ? List.of("Du lịch", "AI Recognized") : tags)
                                .build();
                    }
                }
            }

        } catch (HttpStatusCodeException e) {
            System.err.println("============ LOI HTTP TU GOOGLE VISION ============");
            System.err.println("Status Code: " + e.getStatusCode());
            System.err.println("Response Body: " + e.getResponseBodyAsString());
            System.err.println("=================================================");
        } catch (Exception e) {
            System.err.println("============ LOI HE THONG / CODE ============");
            e.printStackTrace();
            System.err.println("=============================================");
        }

        return AiDetectionResponse.builder()
                .location("Không xác định được địa danh")
                .slug("khong-xac-dinh")
                .coords("N/A")
                .description("Hệ thống không tìm thấy thông tin địa danh nào từ bức ảnh này. Vui lòng thử lại với ảnh rõ cảnh hơn!")
                .confidence(0.0)
                .tags(List.of("Chưa rõ"))
                .build();
    }

    private AiDetectionResponse buildResponse(String locationName, String coords, int confidence) {
        return AiDetectionResponse.builder()
                .location(locationName)
                .slug(toSlug(locationName))
                .coords(coords)
                .description("Địa danh " + locationName + " được nhận diện chính xác thông qua hệ thống Google Cloud Vision.")
                .confidence((double) confidence)
                .tags(List.of("Địa danh", "Du lịch", "AI Recognized"))
                .build();
    }

    private byte[] resizeAndCompressImage(BufferedImage originalImage, int maxPixel) throws Exception {
        int width = originalImage.getWidth();
        int height = originalImage.getHeight();

        if (width > maxPixel || height > maxPixel) {
            if (width > height) {
                height = (height * maxPixel) / width;
                width = maxPixel;
            } else {
                width = (width * maxPixel) / height;
                height = maxPixel;
            }
        }

        BufferedImage resizedImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = resizedImage.createGraphics();
        g.drawImage(originalImage, 0, 0, width, height, null);
        g.dispose();

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ImageIO.write(resizedImage, "jpg", baos);
        return baos.toByteArray();
    }

    private String toSlug(String input) {
        if (input == null) return "";
        String nowhitespace = Pattern.compile("\\s+").matcher(input).replaceAll("-");
        String normalized = Normalizer.normalize(nowhitespace, Normalizer.Form.NFD);
        String slug = Pattern.compile("\\p{InCombiningDiacriticalMarks}+").matcher(normalized).replaceAll("");
        return slug.toLowerCase(Locale.ENGLISH).replaceAll("[^a-z0-9-]", "");
    }
}