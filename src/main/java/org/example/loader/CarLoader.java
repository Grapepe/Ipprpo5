package org.example.loader;

import org.example.model.Car;

import java.util.List;

public interface CarLoader
{
    List<Car> load(String path);
}
