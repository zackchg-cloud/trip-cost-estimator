# Trip Cost Estimator

A JavaFX desktop app that estimates the total cost of a road trip from
distance, fuel price, fuel economy, hotel and food costs per day, trip
length, and attractions.

## Features

- Imperial and metric input: miles/kilometers, dollars per gallon/liter,
  MPG or km/L — all normalized internally before calculating
- Immutable `TripCost` model class separated from the GUI
- Input validation with friendly error handling
- Clean JavaFX form layout

## Design notes

- `TripCost` is a final, immutable class: all fields are set once in the
  constructor, already converted to imperial units, so the cost calculation
  never has to worry about unit mixing.
- Conversion constants live on the model class where they belong, and the
  GUI handles only presentation and unit selection.

## Running it

Requires Java 11 or later with JavaFX.

```bash
javac --module-path /path/to/javafx/lib --add-modules javafx.controls TripCostEstimator.java TripCost.java
java --module-path /path/to/javafx/lib --add-modules javafx.controls TripCostEstimator
```

## Example

- 600 miles, 30 MPG, $3.20/gallon → $64.00 fuel
- Hotel $110/day + food $60/day, 3 days → $510.00
- Attractions $75 → **Total: $649.00**

## Author

Zachery Gunn — Computer Science student at UMGC, U.S. Marine Corps veteran.
