package be.uliege.info0027.deduplication;

import nu.pattern.OpenCV;
import org.opencv.core.*;
import org.opencv.imgcodecs.Imgcodecs;
import org.opencv.imgproc.Imgproc;

public final class ImageSimilarityUtils {

    static {
        OpenCV.loadLocally();
    }

    private ImageSimilarityUtils() {}

    public static Mat preprocessImage(String filePath) {

        Mat src = Imgcodecs.imread(filePath);

        if (src.empty()) {
            throw new RuntimeException(
                    "Cannot read image: " + filePath
            );
        }

        Mat gray = new Mat();

        Imgproc.cvtColor(
                src,
                gray,
                Imgproc.COLOR_BGR2GRAY
        );

        src.release();

        Mat resizedGray = new Mat();

        Imgproc.resize(
                gray,
                resizedGray,
                new Size(256, 256)
        );

        gray.release();

        return resizedGray;
    }

    public static boolean areImagesSimilar(
            String pathOne,
            String pathTwo
    ) {

        Mat imageOne =
                preprocessImage(pathOne);

        Mat imageTwo =
                preprocessImage(pathTwo);

        Mat result = new Mat();

        Imgproc.matchTemplate(
                imageOne,
                imageTwo,
                result,
                Imgproc.TM_CCOEFF_NORMED
        );

        double score =
                result.get(0, 0)[0];

        imageOne.release();
        imageTwo.release();
        result.release();

        return score >= 0.90;
    }

    public static boolean isImageFile(String path) {

        String lower =
                path.toLowerCase();

        return lower.endsWith(".png")
                || lower.endsWith(".jpg")
                || lower.endsWith(".jpeg")
                || lower.endsWith(".bmp")
                || lower.endsWith(".gif");
    }
}