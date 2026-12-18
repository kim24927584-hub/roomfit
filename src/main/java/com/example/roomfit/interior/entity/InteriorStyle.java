package com.example.roomfit.interior.entity;

public enum InteriorStyle {

    MINIMAL("미니멀"),
    SCANDINAVIAN("북유럽"),
    MODERN("모던"),
    JAPANDI("재팬디"),
    INDUSTRIAL("인더스트리얼"),
    CLASSIC("클래식"),
    BOHEMIAN("보헤미안")
    ;

    private final String label;


    InteriorStyle(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
