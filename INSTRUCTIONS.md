# Instruktioner

## Tekniska krav
SLF4J: 2.x
Logback: 1.4.x
JUnit Jupiter: 5.10.x
Loggning (logback.xml):

## Hur du startar programmet
Körbar via IntelliJ, mvn exec:java eller java -jar

Detta dokument beskriver hur du startar spelet, navigerar i menyerna och använder applikationen. Spelet körs helt i konsolen och styrs genom att skriva siffror och trycka Enter.

---

## ▶️ Starta spelet

### 🧭 Huvudmenyn

När spelet startar visas måste du ange ett namn på ett vapen och vad du heter.
Därefter kommer du till en huvudmeny enligt nedan:

[1] - Go on adventure  
[2] - Show info about player  
[3] - Go to the Shop  
[4] - Change difficulty  
[5] - Show Achievements  
[9] - EXIT GAME  
Input Number: _

### Menyval

1 - Go on adventure  
Tar dig till områdesmenyn där du kan utforska världen och slåss mot monster.

2 - Show info about player  
Visar spelarens statistik: HP, XP, level, guld och utrustning.

3 - Go to the Shop  
Öppnar butiken där du kan köpa uppgraderingar med guld du tjänat i strider.

4 - Change difficulty  
Låter dig ändra spelets svårighetsgrad.

5 - Show Achievements  
Visar uppnådda mål som spelaren har uppnått

9 - EXIT GAME  
Avslutar spelet

---

### 🌍 Adventure-menyn

När du väljer Adventure visas:

[1] - Go to Forrest  
[2] - Go to Cave  
[3] - Go to Castle  
[4] - Go to burning Hell  
[0] - Return to main menu  

### Områden

1 - Go to Forrest
Lättare monster, bra för nybörjare.

2 - Go to Cave  
Mellansvåra fiender och bättre loot.

3 - Go to Castle  
Tuffare strider och minibossar.

4 - Go to burning Hell  
Slutspelsområde med hög svårighetsgrad.

0 - Return to main menu
Återgår till huvudmenyn

Skriv siffran för området du vill gå till.

---

### ⚔️ Stridssystemet

Under striden visas:

• ditt HP  
• fiendens HP  
• skada du gör  
• skada du tar  
• specialattacker och specialförsvar  
• loggar från spelets stridssystem

Bossar har ofta:

• specialattacker  
• specialförsvar  
• högre HP  
• högre skada  
• extra belöningar

---

### 💰 Shop

I butiken kan du bland annat:

• köpa vapen  (mer skada)  
• få full hälsa  
• köpa sköld  

Du betalar med guld som du tjänar i strider.

---

### 👹 Difficulty

Du kan ändra svårighetsgrad:

• hur mycket skada monster gör  
• hur mycket HP de har  
• hur mycket XP/guld du får  

---

### 🧝🏻‍♂️ Player Info

Visar spelarens:

• namn  
• level  
• XP  
• HP  
• guld
skydd
• vapen  
• eventuella bonusar

Detta är bra att kontrollera innan du går in i svårare områden.

---

### 🏁 Avsluta spelet

Alternativ 9 i huvudmenyn avslutar spelet

---

### ✔️ Snabbstart

1. Starta Main.java
2. Välj Adventure  
3. Gå till The Forrest  
4. Slåss mot monster  
5. Tjäna XP och guld  
6. Köp bättre vapen och uppgraderingar i Shop  
7. Levla upp och ta dig till svårare områden  
8. Besegra bossar och samla belöningar
