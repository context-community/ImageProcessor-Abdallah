import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.awt.Color;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

//1-GET IMAGE
//2-CONVERT IT --> B&W or GRAY
//3-SET NEW NAME TO THITH IMAGE
//4-SAVE IT


public class Main {

    public static void main(String[] args) throws IOException {

        //----GET IMAGE----
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter image path: ");
        String imagePath = scanner.nextLine();

        BufferedImage image;

        try {
            image = ImageIO.read(new File(imagePath));

            if (image == null) {
                System.out.println("Unsupported image format!");
                return;
            }

        } catch (IOException e) {
            System.out.println("Error: Cannot read image file!");
            return;
        }


        //---SELECT CHOICE----
        System.out.println("\n===== IMAGE PROCESSOR =====");
        System.out.println("1. Convert to Grayscale");
        System.out.println("2. Convert to Black & White");
        System.out.println("3. Exit");

        System.out.print("\nChoose an option: ");
        int choice = scanner.nextInt();
        scanner.nextLine(); // consume leftover newline



        switch (choice) {
            case 1:
                convertToGrayscale(image);
                String grayName = setName(scanner);
                saveImage(image, grayName+ "-grayscale.png");
                break;

            case 2:
                convertToBlackAndWhite(image);
                String bwName = setName(scanner);
                saveImage(image, bwName+ "-black-white.png");
                break;

            case 3:
                System.out.println("Goodbye!");
                return;

            default:
                System.out.println("Invalid option!");
        }

        scanner.close();
    }


    //---- CONVERT2GRAY METHOD----
    public static void convertToGrayscale(BufferedImage image) {

        for (int y = 0; y < image.getHeight(); y++) {
            for (int x = 0; x < image.getWidth(); x++) {

                Color color = new Color(image.getRGB(x, y));

                int red = color.getRed();
                int green = color.getGreen();
                int blue = color.getBlue();

                int gray = (int) (0.299 * red +
                        0.587 * green +
                        0.114 * blue);

                Color newColor = new Color(gray, gray, gray);

                image.setRGB(x, y, newColor.getRGB());
            }
        }
    }

    //---- CONVERT2PUREBLACK&WHITE METHOD----
    public static void convertToBlackAndWhite(BufferedImage image) {

        for (int y = 0; y < image.getHeight(); y++) {
            for (int x = 0; x < image.getWidth(); x++) {

                Color color = new Color(image.getRGB(x, y));

                int red = color.getRed();
                int green = color.getGreen();
                int blue = color.getBlue();

                int gray = (int) (0.299 * red +
                        0.587 * green +
                        0.114 * blue);

                int bw = gray > 127 ? 255 : 0;

                Color newColor = new Color(bw, bw, bw);

                image.setRGB(x, y, newColor.getRGB());
            }
        }
    }


    // --- SET NEW IMG NAME AFTER EDIT---
    public static String setName(Scanner scanner) {
        System.out.print("Enter image name: ");
        return scanner.nextLine();
    }


    //--SAVE IMAGE METHOD--
    public static void saveImage(BufferedImage image, String fileName)
            throws IOException {
        ImageIO.write(image, "png", new File(fileName));

        System.out.println("Image saved successfully: " + fileName);
    }
}

