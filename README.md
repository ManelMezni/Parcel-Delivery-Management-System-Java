# Parcel Delivery Management System

A Java OOP exercise modeling a parcel delivery service, built around the
**Factory** and **Strategy** patterns.

## Domain model

- **`entites.Paquet`** — abstract base for a parcel (client, destination,
  address, whether a delivery confirmation is requested).
  - **`entites.Leger`** — a "light" parcel (≤ 2kg), priced at the
    destination's flat rate.
  - **`entites.Lourd`** — a "heavy" parcel (> 2kg), priced per kg, and
    carrying extra info (nature and declared value of the contents).
- **`entites.Fabrique`** — a factory that picks `Leger` or `Lourd` for you
  based on the parcel's weight.
- **`entites.FormuleCalcul`** — functional interface used by `Leger`/`Lourd`
  to compute the price (`p -> ...`), so the pricing formula is a plain
  lambda attached to each subclass.
- **`entites.Client`** / **`entites.Destination`** — simple value holders;
  `Client` uses a fluent/builder-style setters (`new Client().setNom(x).setTel(y)`).

## Project structure

```
Parcel-Delivery-Management-System/
├── pom.xml
└── src/main/java/
    ├── entites/   Client, Destination, Paquet, Leger, Lourd, Fabrique, FormuleCalcul
    ├── tests/     Test.java          # original scripted demo
    └── app/       App.java           # interactive console front end (new)
```

## Running it

### Interactive front end
```bash
mvn compile exec:java
```

or without Maven:

```bash
javac -d out $(find src -name "*.java")
java -cp out app.App
```

`App` lets you register destinations (flat rate + per-kg rate) and clients,
then create parcels through `Fabrique` (which decides light vs. heavy for
you) and see the computed price.

### Original scripted demo
```bash
java -cp out tests.Test
```

## Notes

Reorganized from a single flat folder into a standard Maven layout, matching
the packages already declared in the original files (`entites`, `tests`).
Two small, backward-compatible additions were made to `Destination` — a
`getNom()` getter and a `toString()` — since the class previously had no way
to read its name back out or print itself nicely; nothing else was changed.
