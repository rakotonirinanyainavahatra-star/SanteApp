package servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;

public class QrCodeServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int id;
        try {
            id = Integer.parseInt(req.getParameter("id").trim());
        } catch (Exception e) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "id invalide");
            return;
        }

        // le lien que le téléphone ouvrira : le JSON du patient
        String url = "http://" + req.getServerName() + ":" + req.getServerPort()
                   + req.getContextPath() + "/patient?id=" + id;

        try {
            BitMatrix matrice = new MultiFormatWriter().encode(url, BarcodeFormat.QR_CODE, 250, 250);
            resp.setContentType("image/png");
            MatrixToImageWriter.writeToStream(matrice, "PNG", resp.getOutputStream());
        } catch (Exception e) {
            throw new ServletException("Erreur génération du QR code", e);
        }
    }
}