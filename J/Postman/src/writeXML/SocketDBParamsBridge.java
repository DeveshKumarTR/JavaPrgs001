package writeXML;

import java.io.File;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;


public class SocketDBParamsBridge {

    public static void main(String[] args) {
        DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
        DocumentBuilder dBuilder;
        try {
            dBuilder = dbFactory.newDocumentBuilder();
            Document doc = dBuilder.newDocument();
            //add elements to Document
            Element rootElement =
                doc.createElementNS("https://www.oledb.com/dbConnector", "DatabaseConfig");
            //append root element to document
            doc.appendChild(rootElement);

            //append first child element to root element
            rootElement.appendChild(getEmployee(doc, "1", "com.mysql.jdbc.Driver", "jdbc:mysql://localhost:3306", "root", "root123"));

            //append second child
            rootElement.appendChild(getEmployee(doc, "2", "com.oracle.jdbc.Driver", "jdbc:oracle://localhost:1111/", "root", "root123"));

            //for output to file, console
            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            //for pretty print
            transformer.setOutputProperty(OutputKeys.INDENT, "yes");
            DOMSource source = new DOMSource(doc);

            //write to console or file
            StreamResult console = new StreamResult(System.out);
            StreamResult file = new StreamResult(new File("C:\\Users\\u0123975\\eclipse-workspace\\Postman\\src\\writeXML\\dbConfig.xml"));

            //write data
            transformer.transform(source, console);
            transformer.transform(source, file);
            System.out.println("DONE");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    private static Node getEmployee(Document doc, String id, String jdbcDriver, String dbUrl, String dbUser,
            String dbPassword) {
        Element sql = doc.createElement("sql");

        //set id attribute
        sql.setAttribute("id", id);

        //create name element
        sql.appendChild(getEmployeeElements(doc, sql, "JDBC_DRIVER", jdbcDriver));

        //create age element
        sql.appendChild(getEmployeeElements(doc, sql, "DB_URL", dbUrl));

        //create role element
        sql.appendChild(getEmployeeElements(doc, sql, "USER", dbUser));

        //create gender element
        sql.appendChild(getEmployeeElements(doc, sql, "PASS", dbPassword));

        return sql;
    }


    //utility method to create text node
    private static Node getEmployeeElements(Document doc, Element element, String name, String value) {
        Element node = doc.createElement(name);
        node.appendChild(doc.createTextNode(value));
        return node;
    }

}
