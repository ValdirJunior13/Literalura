package Literalura.demo.DTO;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class GutendexAuthor {
    private String name;
    private Integer birth_year;
    private Integer death_year;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public Integer getBirthYear() { return birth_year; }
    public void setBirthYear(Integer birth_year) { this.birth_year = birth_year; }
    
    public Integer getDeathYear() { return death_year; }
    public void setDeathYear(Integer death_year) { this.death_year = death_year; }
}
