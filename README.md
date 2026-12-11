# Volleyball Simulation

A console simulation of a volleyball tournament written in Java, built as a university project at Wrocław University of Science and Technology.

## Features

- Knockout tournament with 8 teams: quarter-finals, semi-finals and a final, with random pairings
- Five player positions: attacker, blocker, libero, receiver and setter
- Rally outcomes based on player attributes (skill, energy, morale and a position-specific stat) combined with randomness
- Random injuries and substitutions with players of the same position
- Morale and energy updates after each match
- Match statistics and player parameters saved to CSV files

## How it works

Each team has a roster of players, 7 of whom are chosen to play: 1 attacker, 2 receivers, 2 blockers, 1 libero and 1 setter.

A rally starts with a serve. After a successful serve, the receiving team tries to receive the ball. A good reception leads to a set and an attack. After a poor reception, the libero tries to save the ball. The attack is then challenged by an opposing blocker.

A set is played to 25 points and must be won by at least 2 points. In this simplified model, every match consists of exactly 3 sets, and the team that wins more of them wins the match.

## Technologies

- Java 17
- Gradle
- JUnit 5

## Getting started

You need JDK 17 or newer.

Run the simulation:

```bash
./gradlew run
```

Run the tests:

```bash
./gradlew test
```

On Windows, use `gradlew.bat` instead of `./gradlew`.

## Output files

| File | Contents |
|---|---|
| `statistics.csv` | Set scores, attacks, blocks, receptions, saves and the winner of each match |
| `PlayersParametres.csv` | Morale, energy, skill and injury status of the players before each match |

Both files are overwritten when a new tournament starts.

## Project structure

```
src/
├── main/java/
│   ├── Main.java                  # creates teams and starts the tournament
│   ├── Tournament.java            # tournament interface
│   ├── VolleyballTournament.java  # knockout stages
│   ├── Match.java                 # match logic and statistics export
│   ├── Set.java                   # rally and scoring logic
│   ├── Team.java                  # lineup, substitutions, team statistics
│   ├── Player.java                # abstract player class
│   └── Attacker, Blocker, Libero, Receiver, Setter
└── test/java/                     # unit tests
```
## Authors and contributions

This project was developed by a team of two.

### Irina Andrieieva
- Designed the abstract `Player` class and the five player positions
- Implemented team management: lineup selection, injuries and substitutions
- Wrote unit tests for players and teams

### Kristina Andrieieva
- Implemented the match and set logic, including rallies and scoring
- Built the tournament stages and set up the teams
- Added CSV export and wrote unit tests for matches and sets

### Shared work
- Project design, debugging and documentation
