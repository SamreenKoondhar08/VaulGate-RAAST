package com.gmail.moeez.spring.services;

import com.gmail.moeez.spring.Application;
import com.gmail.moeez.spring.ui.util.UIUtils;
import com.gmail.moeez.spring.ui.views.MainLayout;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageConfig;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.helger.commons.base64.Base64InputStream;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.server.InputStreamFactory;
import com.vaadin.flow.server.StreamResource;
import com.vaadin.flow.server.VaadinServletService;
import com.vaadin.flow.spring.SpringVaadinSession;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.IOUtils;


import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.*;
import java.net.URL;
import java.nio.file.*;
import java.util.*;

public class QRCode {

//    private final String LOGO = UIUtils.IMG_PATH + "logos/illico_cash.png";
//    private String LOGO = UIUtils.IMG_PATH + "logos/word_illico_cash.png";

//    This is the Logo data in base64
    private String LOGO = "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";

    private final int WIDTH = 300;
    private final int HEIGHT = 300;

    public byte[] generate(String content) {
        // Create new Configuration that specifies the error correction
        Map<EncodeHintType, ErrorCorrectionLevel> hints = new HashMap<>();
        hints.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.H);

        QRCodeWriter writer = new QRCodeWriter();
        BitMatrix bitMatrix = null;
        ByteArrayOutputStream os = new ByteArrayOutputStream();

        try {
            // Create a qr code with the url as content and a size of WxH px
            bitMatrix = writer.encode(content, BarcodeFormat.QR_CODE, WIDTH, HEIGHT, hints);

            // Load QR image
            BufferedImage qrImage = MatrixToImageWriter.toBufferedImage(bitMatrix, getMatrixConfig());

            // Load logo image
            BufferedImage overly = getOverly(LOGO);
//            Image overly = new com.vaadin.flow.component.html.Image(UIUtils.IMG_PATH + "logos/illico_cash.png", "");

            // Calculate the delta height and width between QR code and logo
            int deltaHeight = qrImage.getHeight() - overly.getHeight();
            int deltaWidth = qrImage.getWidth() - overly.getWidth();

            // Initialize combined image
            BufferedImage combined = new BufferedImage(qrImage.getHeight(), qrImage.getWidth(), BufferedImage.TYPE_INT_ARGB);
            Graphics2D g = (Graphics2D) combined.getGraphics();

            // Write QR code to new image at position 0/0
            g.drawImage(qrImage, 0, 0, null);
            g.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1f));

            // Write logo into combine image at position (deltaWidth / 2) and
            // (deltaHeight / 2). Background: Left/Right and Top/Bottom must be
            // the same space for the logo to be centered
            g.drawImage(overly, (int) Math.round(deltaWidth / 2), (int) Math.round(deltaHeight / 2), null);

            // Write combined image as PNG to OutputStream
            ImageIO.write(combined, "png", os);
            // Store Image
//            Files.copy( new ByteArrayInputStream(os.toByteArray()), Paths.get(DIR + generateRandoTitle(new Random(), 9) +ext), StandardCopyOption.REPLACE_EXISTING);

            return os.toByteArray();

        } catch (WriterException e) {
            e.printStackTrace();
            //LOG.error("WriterException occured", e);
        } catch (IOException e) {
            e.printStackTrace();
            //LOG.error("IOException occured", e);
        }finally{
            try {
                os.close();
            }catch(Exception e){
                e.printStackTrace();
            }
        }

        return null;
    }

    private BufferedImage getOverly(String LOGO) throws IOException {
//        URL url = new URL(LOGO);
//        return ImageIO.read(url);
//        File image = new File("frontend/images/word_illico_cash.png");
//        String tempLocation = image.getAbsolutePath();
//        Boolean temp3 = image.exists();

//        File image = new File("frontend" + File.separator + "images" + File.separator + "word_illico_cash.png");
//        return ImageIO.read(image);

//        File image = (getClass().getResourceAsStream("").read());

//        File image = new File(LOGO);


//        File image = new File(new Base64InputStream(Base64.getDecoder().decode(LOGO));
//        return ImageIO.read(image);
        return ImageIO.read(new ByteArrayInputStream(Base64.getDecoder().decode(LOGO)));
    }


    private MatrixToImageConfig getMatrixConfig() {
        // ARGB Colors
        // Check Colors ENUM
        return new MatrixToImageConfig(Colors.WHITE.getArgb(), Colors.ORANGE.getArgb());
    }

    public enum Colors {

        BLUE(0xFF40BAD0),
        RED(0xFFE91C43),
        PURPLE(0xFF8A4F9E),
        ORANGE(0xFFF4B13D),
        WHITE(0xFFFFFFFF),
        BLACK(0xFF000000),
        GRAY(0xFFA9A8A8);

        private final int argb;

        Colors(final int argb){
            this.argb = argb;
        }

        public int getArgb(){
            return argb;
        }
    }


    private InputStream convertToFile(byte[] imageData){
        return new ByteArrayInputStream(imageData);
    }
}