# Warenverwaltungssystem

> Löse dieses Projekt in Einzelarbeit.

## Ausgangslage

Die Firma Selecto betreibt Snack- und Getränkeautomaten. In diesen Automaten bieten sie folgende Produkte an:

- Snacks: Chips, Schokoriegel, Gummibärchen, Studentenfutter, Salzstangen, Nussmischungen, Müsliriegel, Kekse, Erdnüsse, Mini-Salamis, KitKat, Twix, Snickers, Mars, Bounty, Kinder Bueno, Milka-Schokolade, Tuc-Cracker, Oreos, Popcorn, Nussriegel.
- Getränke: Frucht-Smoothies, Eiskaffee, Energy-Drinks, Fruchtsaft, Wasser, Cola, Eistee.

### Automaten

In einem Automaten gibt es 4 verschiedene Snack-Arten und 2 Getränkearten. Es gibt maximal 5 Stück pro Snack-Art und 3 Stück pro Getränkeart.

Der Bestand eines Automaten könnte also folgender sein:

- Schokoriegel: 1
- Gummibärchen: 5
- Chips: 0
- Oreos: 1
- Eistee: 3
- Energy-Drinks: 5

### Warenhaus

Im Warenhaus werden die Snacks und Getränke gelagert. Es hat entsprechend auch einen Lagerbestand und wenn Produkte leer gehen, müssen sie nachbestellt werden.

## Auftrag

Selecto braucht eine Applikation, um die Produkte, Automaten und das Warenhaus zu verwalten. Ihr Budget ist knapp, daher lassen sie nur das Backend entwickeln. Das Frontend werden Sie danach selber entwickeln.

### Produkte

Ein Produkt hat einen Preis und Namen. Ausserdem ist erkenntlich, ob es ein Getränk oder ein Snack ist. Es können neue Produkte ins Sortiment aufgenommen werden.

### Automaten

Selecto hat jeweils einen Automaten am Barfüsserplatz, Tellplatz, Claraplatz, Messeplatz und Bahnhof.

Ein Automat hat, wie oben beschrieben, 4 Snacks und 2 Getränke. Von allen Produkten ist der aktuelle Bestand gespeichert. Wenn ein Produkt an einem Automaten bezogen wird, sendet dieser eine Anfrage an das System. Das System aktualisiert den Bestand. Wenn von einem Produkt keines mehr Übrig ist, wird automatisch eine Bestellung an das Warenhaus ausgelöst. Wenn die Lieferung im Warenhaus als erledigt markiert wurde, wird von dem Produkt der Lagerbestand wieder auf das Maximum gesetzt.

### Warenhaus

Das Warenhaus hat Vorrat von allen Produkten. Ausserdem hat das Lagerhaus eine Liste von Lieferaufträgen zu den einzelnen Automaten. Diese können nach dem ausliefern einzeln als erledigt markiert werden. Wenn von einem Produkt weniger als 10 Stück im Lager sind, soll manuell eine Bestellung von 50 Stück an den Lieferanten ausgelöst werden können. Sobald die Lieferung ankommt, wird der Lagerbestand aktualisiert. Gehe davon aus, dass immer exakt das geliefert wird, was bestellt wurde.

## Dokumentation

Beschreiben den Aufbau der Applikation anhand einer technischen Dokumentation. Die Dokumentation beinhaltet mindestens folgendes:

- ERM von deinen modellierten Daten.
- Übersicht der API-Endpunkte. (auch als `.yml` Datei im Anhang ok)
- Übersichtliche Diagramme um die Einzelnen Abläufe der Anfragen zu verstehen.

## Hinweis

- Identifiziere als erstes die Entitäten, deren Relationen und Eigenschaften. Überlege dir erst danach, wie du die verschiedenen Operationen umsetzen möchtest. Gehe dabei Schritt für Schritt vor. Bei komplexen Aufgaben kann es äusserst hilfreich sein, zuerst Tests zu schreiben, um das Problem und die erwartete Lösung besser zu verstehen.
- Unterschätze den Aufwand für die Dokumentation nicht.

## Bonusaufgabe: Produkte ersetzen

Ein Produkt kann ersetzt werden. Z.B. Oreos mit Snickers. Dieser Austausch wird über einen Endpunkt an dem Automaten "angemeldet". Sobald es dann keine Oreos mehr gibt, werden sie mit Snickers ausgetauscht und eine Bestellung für Snickers wird ausgelöst.
