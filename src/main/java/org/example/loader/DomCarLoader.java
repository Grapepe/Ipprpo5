package org.example.loader;

import org.example.model.Car;
import org.example.model.CarCategory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/** Загрузка через DOM-парсер. */
public class DomCarLoader implements CarLoader {

    @Override
    public List<Car> load(String path) {
        try {
            Document doc = DocumentBuilderFactory.newInstance()
                    .newDocumentBuilder().parse(new File(path));
            NodeList nodes = doc.getElementsByTagName("car");
            List<Car> cars = new ArrayList<>();
            for (int i = 0; i < nodes.getLength(); i++) {
                Element e = (Element) nodes.item(i);
                cars.add(Car.builder()
                        .id(Integer.parseInt(e.getAttribute("id")))
                        .brand(text(e, "brand"))
                        .model(text(e, "model"))
                        .category(CarCategory.fromString(text(e, "category")))
                        .pricePerDay(Double.parseDouble(text(e, "pricePerDay")))
                        .quantity(Integer.parseInt(text(e, "quantity")))
                        .build());
            }
            return cars;
        } catch (Exception ex) {
            throw new DataLoadException("Ошибка чтения XML (DOM): " + path, ex);
        }
    }

    private String text(Element parent, String tag) {
        return parent.getElementsByTagName(tag).item(0).getTextContent().trim();
    }
}
