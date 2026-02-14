package com.javahongkong.bootcamp.exercise;

import java.util.Objects;

public class Person extends AccountHolder {
  private String firstName;
  private String lastName;

  public Person(String firstName, String lastName, int idNumber) {
    // complete the function
    super(idNumber);
    this.firstName = firstName;
    this.lastName = lastName;
  }

  public String getFirstName() {
    // complete the function
    return this.firstName;
  }

  public String getLastName() {
    // complete the function
    return this.lastName;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o)
      return true;
    if (!(o instanceof Person))
      return false;
    Person person = (Person) o;
    return Objects.equals(super.getIdNumber(), person.getIdNumber())
        && Objects.equals(this.lastName, person.getLastName())
        && Objects.equals(this.firstName, person.getFirstName());
  }
}
