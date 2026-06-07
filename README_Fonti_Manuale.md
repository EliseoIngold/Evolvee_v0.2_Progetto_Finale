# Evolvee_v0.2

## Fonti utilizzate

# Di seguito sono raccolte le fonti usate durante sviluppo, configurazione e test del progetto, con una breve spiegazione del loro utilizzo.


1. Gradle
	- Link: https://gradle.org/
	- Uso: caricamento delle dipendenze per unit test (build.gradle)

2. Java SE 8 Class API (Oracle)
    - Link: https://docs.oracle.com/javase/8/docs/api/java/lang/Class.html#getSimpleName--
    - Uso: controllo dei nomi 
	- Link: https://docs.oracle.com/javase/8/docs/api/java/lang/Class.html#getSuperclass--
	- Uso: verifica dell'ereditarieta nei test tramite reflection.
	- Link: https://docs.oracle.com/javase/8/docs/api/java/lang/Class.html#getDeclaredMethods--
	- Uso: controllo della presenza di metodi dichiarati (es. reset) nei test.

3. LibGDX wiki
	- Link: https://libgdx.com/wiki/file-handling
    - Uso: scrittura e lettura in file .txt

4. ChatGPT
(USATO COME TOOL DI SUPPORTO, NON COME MANO D'OPERA, UTILE PER VELOCIZZARE CONTROLLI E SOPRATTUTO OTTENERE RAPIDAMENTE LE INFORMAZIONI E FONTI SU COME RISOLVERE UN PROBLEMA)
	 - Link: https://chat.openai.com/
	 - Uso: supporto alla scrittura della documentazione, uso di comandi in cmd per sistemare i problemi con l'editor e le cache di gradle su VSC (ho usato VSC invece di IntelliJ per mia preferenza e per risparmiare memoria sul PC), spiegazioni sulla sintassi, organizzazione documentazione e revisione di parti di codice/test (utile per trovare l'origine delle eccezioni visto che con libGDX sono poco chiare).

# GUIDA AL GIOCO.

1. Avanti con il dialogo (salta al prossimo!) e minigioco          -->   SPAZIO
2. Selezione della pietra (se vado oltre torna al primo)           -->   Frecce direzionali <- | ->
3. Conferma della pietra (per evitare invii di SPAZIO involontari) -->   ENTER
4. Chiudere il gioco e salvare                                     -->   ESC



