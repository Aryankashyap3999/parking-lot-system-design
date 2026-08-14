# Parking Lot System Design

## Requirement Analysis

Design a parking lot system with the following capabilities:

- Hold **N** cars and bikes.
- Each parking lot has a unique number determined by its distance from the entry point, starting at **1**.
- **Automated ticketing** — no human intervention at entry/exit.
- On entry: capture the vehicle's registration number and color, then assign a parking slot.
- On exit: mark the assigned slot as available again.
- **Bikes** can be parked in the nearest empty spot (any type).
- **Cars** can only be parked in the nearest empty **car** spot.
- Configurable number of slots for electric cars and bikes.
- On exit, support payment via **cash**, **card**, or **FastTag**.
- Support **multiple floors**.
- **Hourly pricing** differs for bikes and cars.

## Functional Requirements

- Given a vehicle, park it and issue a ticket.
- Given a vehicle, unpark it and process payment.
- Given a spot, find the parked vehicle in it.
- Given a vehicle registration number, find the spot where it is parked.
- Return registration numbers of all cars of a particular color.
- Return all spot/slot numbers where cars of a given color are parked.
