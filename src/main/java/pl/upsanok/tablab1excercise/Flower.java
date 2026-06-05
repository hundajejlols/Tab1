package pl.upsanok.tablab1excercise;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Flower {
    private Integer id;
    private String name;

    public Flower() {
    }

    public Flower(Integer id, String name) {
        this.id = id;
        this.name = name;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}