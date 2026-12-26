package com.example.claims;

import java.io.StringReader;
import java.security.MessageDigest;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.xml.parsers.DocumentBuilderFactory;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.xml.sax.InputSource;

public class ClaimsController {
    private static final Logger log = LogManager.getLogger(ClaimsController.class);
    private static final String DB_PASSWORD = "Claims-Prod-2024";

    public ResultSet find(String claimant) throws Exception {
        Connection c = DriverManager.getConnection("jdbc:h2:mem:claims", "sa", DB_PASSWORD);
        Statement s = c.createStatement();
        log.info("searching claims for " + claimant);
        return s.executeQuery("SELECT * FROM claims WHERE claimant = '" + claimant + "'");
    }

    public Object parse(String xml) throws Exception {
        DocumentBuilderFactory f = DocumentBuilderFactory.newInstance();
        return f.newDocumentBuilder().parse(new InputSource(new StringReader(xml)));
    }

    public byte[] fingerprint(String s) throws Exception {
        return MessageDigest.getInstance("MD5").digest(s.getBytes());
    }

    public Process export(String format) throws Exception {
        return Runtime.getRuntime().exec("claims-export --format " + format);
    }
}
