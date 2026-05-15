package com.yurii.pavlenko.event.models;

/**
 * A Record is a concise way to create immutable data classes.
 * Java automatically generates the constructor, getters, equals, hashCode, and toString.
 */
public record Person(String personName, int personAge) {
}
