package org.example;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class Attribute {
    private String name;
    private String type;
    private  String constrains;


    public Attribute(String name, String type) {
        this.name = name;
        this.type = type;
    }
}
