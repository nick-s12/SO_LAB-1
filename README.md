# Java Loading Screen [Timer & TimerTask Demo]
Acest proiect a fost creat pentru a demonstra muncă în echipă în controlul versiunilor și utilizarea multithreading-ului în Java.
Implementează un mic program Swing care funcționează ca un **ecran de încărcare a unui joc** cu imagini rotative și o bară de progres.

---


## DESCRIERE
Acest program simulează o experiență de ecran de încărcare dintr-un joc video:
- Afișează imagini care se schimbă în fiecare secundă.
- Umple o bară de progres pentru a simula progresul de încărcare.
- Afișează mesaj "Încărcare finalizată!" când este finalizat.
- Rulează atât schimbarea imaginilor, cât și actualizările de progres în paralel, folosind clasele Timer și TimerTask din Java.

Demonstrează:
- Planificarea sarcinilor în paralel, rularea independentă a două timere la intervale diferite.

---


## CERERI
- **Java Development Kit (JDK):** 24.0.2  
- Lucrează cu JDK 17+

---


## CONSTRUIRE ȘI RULARE
1. Clonează și treci la branch:

```bash
git clone https://github.com/SylyAra/IA-231.git
cd REPO
git checkout IA-231-9
```

2. Compilează:

```bash
javac -d build src/*.java
```

3. Copie resurse (imaginile):

```bash
cp -r resources/* build/
```

4. Construiește:

```bash
java -cp build LoadingScreen
```

---


## DEMO
Când rulezi programul, vei vedea o fereastră mică care arată un mini ecran de încărcare dintr-un joc, schimbând imaginile și completând bara de progres până când ajunge la 100%.

![DemoImage](docs/app_demo.gif)

---


## AUTORI
- [@nick-s12](https://github.com/nick-s12)
- [@daniel-stratulat](https://github.com/daniel-stratulat)

