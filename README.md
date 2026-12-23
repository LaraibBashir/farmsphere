# FarmSphere

**A Java Swing application for keeping animal records, built to practise choosing data structures.**

FarmSphere stores details of animals on a farm, in a zoo or in a shelter: type, name, age, health, species, quantity and a photo. Records can be added, searched and deleted through a desktop interface.

**Status:** completed academic project for Data Structures & Algorithms (SE-203L), 3rd semester.

**Stack:** Java · Swing · file I/O

![Searching for an animal shows its photo](docs/screenshots/search-result.png)

## Features

- Add an animal, with checks that age and quantity are numbers
- Attach a JPG or PNG photo
- Search by name, ignoring letter case
- Delete the selected record
- Append each new record to `animal_details.txt`

| Attaching a photo | The animal list |
|---|---|
| ![File chooser](docs/screenshots/image-upload.png) | ![Animal list](docs/screenshots/animal-list.png) |

## Data structures

| Structure | Used for | Cost |
|---|---|---|
| `LinkedList<Animal>` | Main record store | Add O(1); search and delete by position O(n) |
| `Queue<String>` | Names in the order they were added | Add and remove O(1) |
| `Stack<String>` | List of default image paths | Push O(1) |

```mermaid
flowchart TD
    A["Fill in the form"] --> B{"Age and quantity numeric?"}
    B -->|No| E["Show an error"]
    B -->|Yes| C["Create Animal"]
    C --> D["Add to LinkedList"]
    D --> F["Add name to Queue"]
    F --> G["Update the on-screen list"]
    G --> H["Append to animal_details.txt"]
```

### Looking back at the choices

<!-- CONFIRM: drafted from the code, not from your own words. Rewrite in your voice before publishing. -->

Only the linked list drives what the user sees. Search walks the list from the start, which is fine for a few hundred records. A `HashMap` keyed by a unique ID would make lookup O(1) and allow two animals to share a name. The queue and stack met the coursework requirement but are not read by any feature, so I would remove them today or give them a real job, such as using the stack for undo.

## Setup

**You need:** JDK 8 or later.

```bash
git clone https://github.com/LaraibBashir/farmsphere.git
cd farmsphere
javac -d out src/DSA.java
java -cp out DSA
```

Sample photos are in `Animal pics/`.

## Known limitations

- **Records are written to the file but never loaded**, so the list is empty after a restart.
- **Deleting does not update the file**, and removes the first name in the queue rather than the selected one.
- **A photo carries over** to animals added later until another is chosen.
- **Search returns the first exact match** only.
- **Text details can be hidden** below the photo at the default window size.
- Interface and logic share one class, and there are no automated tests.

## Next steps

1. Load saved records at start-up and rewrite the file after a deletion.
2. Give each animal a unique ID.
3. Separate the record store from the interface and unit-test it.

## Team

University group project at Sir Syed University of Engineering & Technology, Karachi, supervised by Engr. Sara Gohar.

**Laraib Bashir** wrote the project documentation and tested the interface. The other members were Maheen Mughal, Kashaf Khan and Kabshah Kashif.
