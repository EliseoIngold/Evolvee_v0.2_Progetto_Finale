package io.github.some_example_name;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.ObjectMap;
import com.badlogic.gdx.utils.ScreenUtils;

import io.github.some_example_name.Modules.Creatures.Enemy;
import io.github.some_example_name.Modules.Creatures.Player;
import io.github.some_example_name.Modules.Dialogue.Dialogue;
import io.github.some_example_name.Modules.MiniGames.AttackGame;
import io.github.some_example_name.Modules.MiniGames.DodgeGame;

//Considerazione personale: la classe Main è troppo lunga, pensavo che tenere i giochi in tempo reale nelle classi sarebbe bastato a mantenerlo snello ma mi sono ritrovato a fare blocchi molto simili,
//avendo più tempo avrei estratto blocchi simili in metodi o classi gestionali a parte.

/** Implementazione di {@link com.badlogic.gdx.ApplicationListener} condivisa tra tutte le piattaforme. */
public class Main extends ApplicationAdapter {
    private SpriteBatch batch;
    private ShapeRenderer shapeRenderer;
    // dizionario con le immagini a schermo intero e con il loro nome
    private final ObjectMap<String, Texture> slides = new ObjectMap<>();
    private Music bgm;

    private Dialogue dialoguer;

    private Player player;
    private Enemy spiritomb;
    private AttackGame attackGame;
    private DodgeGame dodgeGame;

    private boolean stoneSelection = false;
    private boolean talking = false;
    private boolean introduzione = true;
    private boolean dialogo_1 = false;
    private boolean tutorial_combattimento = false;
    private boolean tutorial_attacco = false;
    private boolean loop_dodge = false;
    private boolean evento_roccia = false;
    private boolean combattimento_finale = false;
    private boolean finalBattlePlayerTurn = true;
    private boolean finalBattleMessage = false;
    private boolean finalBattleRoundStarted = false;
    private boolean finalBattleOver = false;
    private boolean finalBattleResultShown = false;

    private int current_line = 0;
    private int selectedStone = 0;
    private int finalRoundPlayerHp = 0;
    private int finalRoundEnemyHp = 0;
    private int finalBattleDamage = 0;
    private boolean finalBattleDamageToEnemy = true;

    private float time = 0f;

    @Override
    /** Inizializza sprite, giochi, personaggi, texture e musica di sottofondo. */
    public void create() {
        batch = new SpriteBatch();
        shapeRenderer = new ShapeRenderer();
        dialoguer = new Dialogue();
        player = new Player("Eevee", 100, 0);
        spiritomb = new Enemy("Spiritomb", 100, 20);
        attackGame = new AttackGame();
        dodgeGame = new DodgeGame();
        slides.put("Types", new Texture(Gdx.files.internal("Slides/Types.png")));
        slides.put("Jumping", new Texture(Gdx.files.internal("Slides/Jumping.png")));
        slides.put("Falling", new Texture(Gdx.files.internal("Slides/Falling.png")));
        slides.put("Rockfall", new Texture(Gdx.files.internal("Slides/RockFall.png")));
        slides.put("Pietre", new Texture(Gdx.files.internal("Slides/Pietre.png")));
        bgm = Gdx.audio.newMusic(Gdx.files.internal("bgm.wav"));
        bgm.setLooping(true);
        bgm.play();

        loadQuickSaveIfPresent();
    }

    @Override
    /** Gestisce il flusso principale del gioco e disegna la scena corrente. */
    public void render() {
        ScreenUtils.clear(Color.DARK_GRAY);
        // salvataggio rapido: premendo ESC salvo lo stato corrente e chiudo il gioco
        if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
            quickSave();
            Gdx.app.exit();
            return;
        }
        // gestisco gli eventi di gioco con delle switch (gli if fanno da interruttori)
        if (introduzione) {
            time += Gdx.graphics.getDeltaTime(); 
            String[] lines_slide1 = {"I pokemon...","creature magiche e uniche\nciascuno con il suo elemento.","alcuni pokemon sono particolarmente forti \nsu altri."};
            String[] lines_slide2 = {"Questo vale per molti pokemon,\nma non per Eevee.","Eevee non è particolarmente forte contro \naltri tipi","il tipo di Eevee è detto 'Normale'"};
            String[] lines_slide3 = {"Un bel giorno, Eevee cadde in una grotta.","Eevee, svegliati.","Svegliati","!!!SVEGLIATI!"};

            if (current_line<lines_slide1.length){
                dialoguer.draw(lines_slide1[current_line], batch, slides.get("Types"));
            }
            else if (current_line<lines_slide1.length+lines_slide2.length){
                dialoguer.draw(lines_slide2[current_line-lines_slide1.length], batch, slides.get("Jumping"));
            }
            else if (current_line<lines_slide1.length+lines_slide2.length+lines_slide3.length){
                dialoguer.draw(lines_slide3[current_line-lines_slide1.length-lines_slide2.length], batch, slides.get("Falling"));
            }
            if(Gdx.input.isKeyJustPressed(Input.Keys.SPACE) && time > 2f) {
                current_line++;
                dialoguer.reset();
                time = 0f;
                if(current_line >= (lines_slide1.length)+(lines_slide2.length)+(lines_slide3.length)) {
                    current_line = 0;
                    introduzione = false;
                    dialogo_1 = true;

                }
            }
        }

        else if (dialogo_1) {
            time += Gdx.graphics.getDeltaTime(); 
            spiritomb.show(batch);
            player.show(batch);
            String[] lines = {
                "Svegliati, creatura",
                "Cosa ci fai qui?",
                "ti sei perso eh...",
                "lascia che ti aiuti...",
                "NON premere spazio, quando l'indicatore\narriverà al centro dello schermo"
            };
            dialoguer.draw(lines[current_line], batch);
            if(Gdx.input.isKeyJustPressed(Input.Keys.SPACE) && time > 2f) {
                current_line++;
                dialoguer.reset();
                time = 0f;
                if(current_line >= (lines.length)) {
                    current_line = 0;
                    dialogo_1 = false;
                    tutorial_combattimento = true;

                }
            }

        }

        else if (tutorial_combattimento) {
            time += Gdx.graphics.getDeltaTime(); 
            spiritomb.show(batch);
            player.show(batch);
            if (!dodgeGame.isDone()) {
                dodgeGame.play(player);
            }
            else if (!tutorial_attacco) {
                String[] lines;
                if (dodgeGame.isHit()) {
                    lines = new String[] {"Non è così difficile, no?","se fa male, è colpa tua, non mia.","E adesso... non premere il tasto"};
                }else{
                    lines = new String[] {"!!!TI HO DETTO DI NON PREMERE SPAZIO!","Mi stai prendendo in giro? Non riesci nemmeno\na premere un tasto al momento giusto?","Adesso NON premere il tasto"};
                }
                dialoguer.draw(lines[current_line], batch);
                if(Gdx.input.isKeyJustPressed(Input.Keys.SPACE) && time > 2f) {
                    current_line++;
                    dialoguer.reset();
                    time = 0f;
                    if(current_line >= (lines.length)) {
                        current_line = 0;
                        tutorial_attacco = true;
                        attackGame.reset();
                    }
                }   
            }
            else if (tutorial_attacco && !attackGame.isDone()) {
                attackGame.play(player, spiritomb);
            }
            else if (tutorial_attacco && attackGame.isDone()) {
                String[] lines = {"Mi fai il solletico! pietoso.","non sai usare neanche una mossa speciale,\neh?","Allora non meriti il tuo turno,\nperisci."};
                dialoguer.draw(lines[current_line], batch);
                
                if(Gdx.input.isKeyJustPressed(Input.Keys.SPACE) && time > 2f) {
                    current_line++;
                    dialoguer.reset();
                    time = 0f;
                    if(current_line >= (lines.length)) {
                        current_line = 0;
                        tutorial_attacco = false;
                        tutorial_combattimento = false;
                        dodgeGame.reset();
                        loop_dodge = true;
                    }
                }   
            }
        }

        else if (loop_dodge) {
            time += Gdx.graphics.getDeltaTime();
            spiritomb.show(batch);
            player.show(batch);
            if (!dodgeGame.isDone() && !talking) {
                dodgeGame.play(player);
            }
            else if (dodgeGame.isDone()) {
                if (!talking) {
                    talking = true;
                    time = 0f;
                    dialoguer.reset();
                }
                String[] lines = {"ANCORA!"};
                dialoguer.draw(lines[current_line], batch);
                
                if(Gdx.input.isKeyJustPressed(Input.Keys.SPACE) && time > 0.5f) {
                    dialoguer.reset();
                    time = 0f;
                    talking = false;
                    dodgeGame.reset();
                    if (player.getHealth() <= 20) {
                        current_line = 0;
                        loop_dodge = false;
                        evento_roccia = true;
                    }
                }   
            } 
        }

        else if (evento_roccia) {
            time += Gdx.graphics.getDeltaTime(); 
            if(!stoneSelection) {
                String[] lines = {"Proprio quando tutto volgeva al peggio\nEevee fu colpito da una roccia","Che aspetto aveva la pietra che ha colpito\nEevee?"};
                dialoguer.draw(lines[current_line], batch, slides.get("Rockfall"));
                if(Gdx.input.isKeyJustPressed(Input.Keys.SPACE) && time > 2f) {
                    current_line++;
                    dialoguer.reset();
                    time = 0f;
                    if(current_line >= (lines.length)) {
                        current_line = 0;
                        stoneSelection = true;

                    }
                }
            }else {
                String[] stoneDescriptions = {
                    "Pietrafocaia, una pietra che racchiude l'energia\ndel fuoco",
                    "Pietraidrica, una pietra che racchiude l'energia\ndell'acqua",
                    "Pietratuono, una pietra che racchiude l'energia\nelettrica"
                };

                if(Gdx.input.isKeyJustPressed(Input.Keys.LEFT)) {
                    selectedStone--;
                    if (selectedStone < 0) {
                        selectedStone = stoneDescriptions.length - 1;
                    }
                    current_line = 0;
                    dialoguer.reset();
                    time = 0f;
                }
                if(Gdx.input.isKeyJustPressed(Input.Keys.RIGHT)) {
                    selectedStone++;
                    if (selectedStone >= stoneDescriptions.length) {
                        selectedStone = 0;
                    }
                    current_line = 0;
                    dialoguer.reset();
                    time = 0f;
                }

                String[] lines = {
                    stoneDescriptions[selectedStone]
                };
                dialoguer.draw(lines[current_line], batch, slides.get("Pietre"));

                float centerX = Gdx.graphics.getWidth() * (0.2f + 0.3f * selectedStone);
                float topY = 110f;
                drawStoneSelectorTriangle(centerX, topY);

                if(Gdx.input.isKeyJustPressed(Input.Keys.ENTER) && time > 0.5f) {
                    String name = "";
                    switch (selectedStone) {
                        case 0:
                            name = "Flareon";
                            break;
                        case 1:
                            name = "Vaporeon";
                            break;
                        case 2:
                            name = "Jolteon";
                            break;
                        default:
                            break;
                    }
                    if (player != null) {
                        player.dispose();
                    }
                    player=new Player(name, 100, 15);
                    current_line++;
                    dialoguer.reset();
                    time = 0f;
                    if(current_line >= (lines.length)) {
                        current_line = 0;
                        stoneSelection = false;
                        evento_roccia = false;
                        attackGame.reset();
                        dodgeGame.reset();
                        combattimento_finale = true;
                    }
                }

            }
        }

        else if (combattimento_finale) {
            time += Gdx.graphics.getDeltaTime(); 
            spiritomb.show(batch);
            player.show(batch);

            if (!finalBattleOver && !finalBattleMessage) {
                if (!finalBattleRoundStarted) {
                    finalRoundPlayerHp = player.getHealth();
                    finalRoundEnemyHp = spiritomb.getHealth();
                    finalBattleRoundStarted = true;
                }

                if (finalBattlePlayerTurn) {
                    if (!attackGame.isDone()) {
                        attackGame.play(player, spiritomb);
                    } else {
                        int damage = finalRoundEnemyHp - spiritomb.getHealth();
                        finalBattleDamage = damage;
                        finalBattleDamageToEnemy = true;
                        finalBattleMessage = true;
                        finalBattleRoundStarted = false;
                    }
                } else {
                    if (!dodgeGame.isDone()) {
                        dodgeGame.play(player);
                    } else {
                        int damage = finalRoundPlayerHp - player.getHealth();
                        finalBattleDamage = damage;
                        finalBattleDamageToEnemy = false;
                        finalBattleMessage = true;
                        finalBattleRoundStarted = false;
                    }
                }
            }
            else if (!finalBattleOver && finalBattleMessage) {
                String[] lines;
                if (finalBattleDamageToEnemy) {
                    lines = new String[] {"Spiritomb subisce " + finalBattleDamage + " danni!"};
                } else {
                    lines = new String[] {player.getName() + " subisce " + finalBattleDamage + " danni!"};
                }
                dialoguer.draw(lines[current_line], batch);

                if(Gdx.input.isKeyJustPressed(Input.Keys.SPACE) && time > 2f) {
                    dialoguer.reset();
                    time = 0f;
                    current_line = 0;

                    if (player.getHealth() <= 0 || spiritomb.getHealth() <= 0) {
                        finalBattleOver = true;
                        finalBattleResultShown = false;
                    } else {
                        finalBattleMessage = false;
                        finalBattlePlayerTurn = !finalBattlePlayerTurn;
                        attackGame.reset();
                        dodgeGame.reset();
                    }
                }
            }
            else if (finalBattleOver) {
                String[] lines;
                if (!finalBattleResultShown) {
                    if (player.getHealth() <= 0) {
                        lines = new String[] {player.getName() + " è esausto."};
                    } else {
                        lines = new String[] {"Spiritomb è esausto."};
                    }
                } else {
                    lines = new String[] {"Questa è la fine della demo, \ngrazie per aver giocato!"};
                }
                dialoguer.draw(lines[current_line], batch);
                if(Gdx.input.isKeyJustPressed(Input.Keys.SPACE) && time > 2f) {
                    dialoguer.reset();
                    time = 0f;
                    current_line = 0;
                    if (!finalBattleResultShown) {
                        finalBattleResultShown = true;
                    } else {
                        Reset();
                    }
                }
            }
        }
        
    }

    /** Ripristina lo stato iniziale della demo e tutte le risorse di gioco correlate. */
    private void Reset() {
        if (player != null) {
            player.dispose();
        }
        if (spiritomb != null) {
            spiritomb.dispose();
        }
        player = new Player("Eevee", 100, 0);
        spiritomb = new Enemy("Spiritomb", 100, 20);

        current_line = 0;
        selectedStone = 0;
        finalRoundPlayerHp = 0;
        finalRoundEnemyHp = 0;
        finalBattleDamage = 0;
        finalBattleDamageToEnemy = true;
        time = 0f;

        stoneSelection = false;
        talking = false;
        introduzione = true;
        dialogo_1 = false;
        tutorial_combattimento = false;
        tutorial_attacco = false;
        loop_dodge = false;
        evento_roccia = false;
        combattimento_finale = false;
        finalBattlePlayerTurn = true;
        finalBattleMessage = false;
        finalBattleRoundStarted = false;
        finalBattleOver = false;
        finalBattleResultShown = false;

        dialoguer.reset();
        attackGame.reset();
        dodgeGame.reset();
    }

    /** Disegna il triangolo indicatore della pietra selezionata. */
    private void drawStoneSelectorTriangle(float centerX, float topY) {
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        shapeRenderer.setColor(Color.BLACK);
        shapeRenderer.rect(centerX - 18f, topY, 36f, 8f);
        shapeRenderer.rect(centerX - 12f, topY + 8f, 24f, 8f);
        shapeRenderer.rect(centerX - 6f, topY + 16f, 12f, 8f);
        shapeRenderer.end();
    }

    /** Salva uno snapshot minimo dello stato di gioco in quicksave.txt. */
    // QUESTO METODO È STATO FATTO CON VARI SUGGERIMENTI DI CHATGPT, NON È PERFETTO MA FUNZIONA, FORSE AVREI POTUTO USARE UNA CLASSE PER SALVARE E CARICARE, MA NON HO FATTO IN TEMPO
    private void quickSave() {
        FileHandle saveFile = Gdx.files.local("quicksave.txt"); //vado a prendere il file dalla cartella assets, se non esiste viene creato
        StringBuilder data = new StringBuilder(); // uso StringBuilder per costruire il contenuto da salvare in modo automatico con il formato giusto
        data.append("playerName=").append(player != null ? player.getName() : "null").append('\n'); // uso i ternari dentro alle funzioni, poco leggibile ma snellisce il codice (condizione ? return se vero : return sefalso)
        data.append("playerMaxHealth=").append(player != null ? player.getMaxHealth() : -1).append('\n');
        data.append("playerHealth=").append(player != null ? player.getHealth() : -1).append('\n');
        data.append("playerAttack=").append(player != null ? player.getAttack() : -1).append('\n');
        data.append("enemyMaxHealth=").append(spiritomb != null ? spiritomb.getMaxHealth() : -1).append('\n');
        data.append("enemyHealth=").append(spiritomb != null ? spiritomb.getHealth() : -1).append('\n');
        data.append("currentLine=").append(current_line).append('\n');
        data.append("selectedStone=").append(selectedStone).append('\n');
        data.append("introduzione=").append(introduzione).append('\n');
        data.append("dialogo_1=").append(dialogo_1).append('\n');
        data.append("tutorial_combattimento=").append(tutorial_combattimento).append('\n');
        data.append("tutorial_attacco=").append(tutorial_attacco).append('\n');
        data.append("loop_dodge=").append(loop_dodge).append('\n');
        data.append("evento_roccia=").append(evento_roccia).append('\n');
        data.append("combattimento_finale=").append(combattimento_finale).append('\n');
        saveFile.writeString(data.toString(), false, "UTF-8"); // scrivo il contenuto nel file, cancellando il contenuto precedente (false), con la codifica (UTF-8)
    }

    /** Carica il quicksave se presente, altrimenti mantiene lo stato iniziale. */
    // QUESTO METODO È STATO FATTO CON VARI SUGGERIMENTI DI CHATGPT, NON È PERFETTO MA FUNZIONA, FORSE AVREI POTUTO USARE UNA CLASSE PER SALVARE E CARICARE, MA NON HO FATTO IN TEMPO
    private void loadQuickSaveIfPresent() {
        FileHandle saveFile = Gdx.files.local("quicksave.txt"); //vado a prendere il file dalla cartella assets
        if (!saveFile.exists()) {
            return;
        }

        String[] lines = saveFile.readString("UTF-8").split("\\r?\\n"); //divido quando va a capo
        // dizionario per memorizzare le coppie chiave-valore (nome della variabile - suo valore) lette dal file di salvataggio
        ObjectMap<String, String> values = new ObjectMap<>();
        for (String line : lines) {
            // ignoro le righe che non contengono un '=' valido
            int sep = line.indexOf('=');
            if (sep <= 0) {
                continue;
            }
            // divido la riga in chiave e valore e li salvo nel dizionario 
            String key = line.substring(0, sep);
            String value = line.substring(sep + 1);
            values.put(key, value);
        }
        //prendo i valori dal dizionario e li metto
        String playerName = values.get("playerName", "Eevee");
        int playerMaxHealth = parseIntOrDefault(values.get("playerMaxHealth"), 100);
        int playerHealth = parseIntOrDefault(values.get("playerHealth"), 100);
        int playerAttack = parseIntOrDefault(values.get("playerAttack"), 0);
        int enemyMaxHealth = parseIntOrDefault(values.get("enemyMaxHealth"), 100);
        int enemyHealth = parseIntOrDefault(values.get("enemyHealth"), 100);

        if (player != null) {
            player.dispose();
        }
        if (spiritomb != null) {
            spiritomb.dispose();
        }
        // imposto tutte le variabili necessarie per ricreare il momento in cui si è premuto ESC 
        player = new Player(playerName, playerMaxHealth, playerHealth, playerAttack);
        spiritomb = new Enemy("Spiritomb", enemyMaxHealth, enemyHealth, 20);

        current_line = parseIntOrDefault(values.get("currentLine"), 0);
        selectedStone = parseIntOrDefault(values.get("selectedStone"), 0);

        introduzione = parseBooleanOrDefault(values.get("introduzione"), true);
        dialogo_1 = parseBooleanOrDefault(values.get("dialogo_1"), false);
        tutorial_combattimento = parseBooleanOrDefault(values.get("tutorial_combattimento"), false);
        tutorial_attacco = parseBooleanOrDefault(values.get("tutorial_attacco"), false);
        loop_dodge = parseBooleanOrDefault(values.get("loop_dodge"), false);
        evento_roccia = parseBooleanOrDefault(values.get("evento_roccia"), false);
        combattimento_finale = parseBooleanOrDefault(values.get("combattimento_finale"), false);

        stoneSelection = false;
        talking = false;
        finalBattlePlayerTurn = true;
        finalBattleMessage = false;
        finalBattleRoundStarted = false;
        finalBattleOver = false;
        finalBattleResultShown = false;
        finalRoundPlayerHp = 0;
        finalRoundEnemyHp = 0;
        finalBattleDamage = 0;
        finalBattleDamageToEnemy = true;
        time = 0f;

        dialoguer.reset();
        attackGame.reset();
        dodgeGame.reset();
    }
    /*Metodi semplici per snellire il corpo di loadQuickSaveIfPresent, suggeriti da ChatGPT per snellire il codice*/
    private int parseIntOrDefault(String value, int defaultValue) {
        if (value == null) {
            return defaultValue;
        }
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }
    /*Metodi semplici per snellire il corpo di loadQuickSaveIfPresent, suggeriti da ChatGPT per snellire il codice*/
    private boolean parseBooleanOrDefault(String value, boolean defaultValue) {
        if (value == null) {
            return defaultValue;
        }
        if ("true".equalsIgnoreCase(value)) {
            return true;
        }
        if ("false".equalsIgnoreCase(value)) {
            return false;
        }
        return defaultValue;
    }
    
    @Override
    /** Libera tutte le risorse allocate durante l'esecuzione. */
    public void dispose() {
        // faccio il dispose di tutte le texture nel dizionario
        for (Texture texture : slides.values()) {
            texture.dispose();
        }
        batch.dispose();
        shapeRenderer.dispose();
        dialoguer.dispose();
        player.dispose();
        spiritomb.dispose();
        attackGame.dispose();
        dodgeGame.dispose();
        bgm.dispose();
    }
}
