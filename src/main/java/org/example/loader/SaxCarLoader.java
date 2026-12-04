package org.example.loader;

import org.example.model.Car;
import org.example.model.CarCategory;
import org.xml.sax.Attributes;
import org.xml.sax.helpers.DefaultHandler;

import javax.xml.parsers.SAXParserFactory;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/** Загрузка через SAX-парсер. */
public class SaxCarLoader implements CarLoader {

    @Override
    public List<Car> load(String path) {
        try {
            CarHandler handler = new CarHandler();
            SAXParserFactory.newInstance().newSAXParser().parse(new File(path), handler);
            return handler.cars;
        } catch (Exception ex) {
            throw new DataLoadException("Ошибка чтения XML (SAX): " + path, ex);
        }
    }

    private static class CarHandler extends DefaultHandler {
        private final List<Car> cars = new ArrayList<>();
        private final StringBuilder text = new StringBuilder();
        private Car.Builder current;

        @Override
        public void startElement(String uri, String local, String qName, Attributes attrs) {
            text.setLength(0);
            if (qName.equals("car")) {
                current = Car.builder().id(Integer.parseInt(attrs.getValue("id")));
            }
        }

        @Override
        public void characters(char[] ch, int start, int length) {
            text.append(ch, start, length);
        }

        @Override
        public void endElement(String uri, String local, String qName) {
            String value = text.toString().trim();
            switch (qName) {
                case "brand" -> current.brand(value);
                case "model" -> current.model(value);
                case "category" -> current.category(CarCategory.fromString(value));
                case "pricePerDay" -> current.pricePerDay(Double.parseDouble(value));
                case "quantity" -> current.quantity(Integer.parseInt(value));
                case "car" -> cars.add(current.build());
                default -> { }
            }
        }
    }
}
