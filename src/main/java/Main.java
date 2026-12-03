/**
 * Klasa reprezentujaca tworzenie calego turnieju z druzynami i zawodnikami
 */
public class Main {

    /**
     * Glowna metoda klasy, gdzie tworzymy druzyny i zawodkow
     * @param args argumenty
     */
    public static void main(String[] args) {

         /*
          Tworzymy 8 drużyn oraz zawodników dla nich.
          Wybieramy zawodników do rozegrania meczu
         */

        Attacker attacker1 = new Attacker ("Olga", 75, 95, 90, 89 );
        Attacker attacker2 = new Attacker ("Nadia", 86, 85, 79, 65 );
        Setter setter1 = new Setter("Kate",90,69,75,78);
        Setter setter2 = new Setter("Dorota",60,66,77,66);
        Receiver receiver1 = new Receiver("Emily",89,100,66,95);
        Receiver receiver2 = new Receiver("Kate",58,90,93,78);
        Receiver receiver3 = new Receiver("Dorota",60,66,78,88);
        Receiver receiver4 = new Receiver("Ania",68,80,75,66);
        Blocker blocker1 = new Blocker ("Maria",90,69,75,78);
        Blocker blocker2 = new Blocker ("Sofia",68,89,81,81);
        Blocker blocker3 = new Blocker ("Nadia",60,66,78,85);
        Blocker blocker4 = new Blocker ("Magdalena",78,89,66,70);
        Libero libero1 = new Libero ("Lisa",88,90,85,70);
        Libero libero2 = new Libero ("Daria",81,65,90,95);


        Team team1 = new Team ("NetNinjas");

        team1.addPlayer(attacker1);
        team1.addPlayer(attacker2);
        team1.addPlayer(receiver1);
        team1.addPlayer(receiver2);
        team1.addPlayer(receiver3);
        team1.addPlayer(receiver4);
        team1.addPlayer(blocker1);
        team1.addPlayer(blocker2);
        team1.addPlayer(blocker3);
        team1.addPlayer(blocker4);
        team1.addPlayer(libero1);
        team1.addPlayer(setter1);
        team1.addPlayer(setter2);
        team1.addPlayer(libero2);

        team1.choosePlayersForTheGame();

        Attacker attacker21 = new Attacker ("Gabriela", 85, 70, 82, 92 );
        Attacker attacker22 = new Attacker ("Zofia", 67, 81, 76, 78 );
        Setter setter21 = new Setter("Barbara",83,65,82,62);
        Setter setter22 = new Setter("Lena",70,80,55,75);
        Receiver receiver21 = new Receiver("Milena",60,73,64,80);
        Receiver receiver22 = new Receiver("Elina",87,89,78,85);
        Receiver receiver23 = new Receiver("Daria",62,70,52,60);
        Receiver receiver24 = new Receiver("Zuzanna",72,79,82,75);
        Blocker blocker21 = new Blocker ("Marta",60,78,60,65);
        Blocker blocker22 = new Blocker ("Karina", 85,73,81,68);
        Blocker blocker23 = new Blocker ("Lilia",89,77,71,80);
        Blocker blocker24 = new Blocker ("Maja",90,80,65,60);
        Libero libero21 = new Libero ("Stefania",64,83,67,75);
        Libero libero22 = new Libero ("Oliwia",82,65,71,95);


        Team team2 = new Team ("AirForce");

        team2.addPlayer(attacker21);
        team2.addPlayer(attacker22);
        team2.addPlayer(receiver21);
        team2.addPlayer(receiver22);
        team2.addPlayer(receiver23);
        team2.addPlayer(receiver24);
        team2.addPlayer(blocker21);
        team2.addPlayer(blocker22);
        team2.addPlayer(blocker23);
        team2.addPlayer(blocker24);
        team2.addPlayer(libero21);
        team2.addPlayer(setter21);
        team2.addPlayer(setter22);
        team2.addPlayer(blocker22);
        team2.addPlayer(libero22);

        team2.choosePlayersForTheGame();


        Team team3 = new Team ("Gotowe na wszystko");
        Attacker attacker31 = new Attacker("Natalia", 88, 72, 79, 85);
        Attacker attacker32 = new Attacker("Sara", 81, 75, 76, 80);
        Setter setter31 = new Setter("Klaudia", 75, 68, 81, 77);
        Setter setter32 = new Setter("Ewelina", 73, 71, 79, 72);
        Receiver receiver31 = new Receiver("Jagoda", 62, 76, 70, 80);
        Receiver receiver32 = new Receiver("Aniela", 65, 73, 71, 78);
        Receiver receiver33 = new Receiver("Lena", 67, 77, 74, 79);
        Receiver receiver34 = new Receiver("Ula", 63, 70, 72, 75);
        Blocker blocker31 = new Blocker("Monika", 84, 74, 68, 66);
        Blocker blocker32 = new Blocker("Beata", 79, 71, 70, 65);
        Blocker blocker33 = new Blocker("Ilona", 85, 76, 69, 67);
        Blocker blocker34 = new Blocker("Emilia", 82, 72, 71, 63);
        Libero libero31 = new Libero("Izabela", 70, 85, 69, 90);
        Libero libero32 = new Libero("Danuta", 74, 80, 72, 87);

        team3.addPlayer(attacker31);
        team3.addPlayer(attacker32);
        team3.addPlayer(receiver31);
        team3.addPlayer(receiver32);
        team3.addPlayer(receiver33);
        team3.addPlayer(receiver34);
        team3.addPlayer(blocker31);
        team3.addPlayer(blocker32);
        team3.addPlayer(blocker33);
        team3.addPlayer(blocker34);
        team3.addPlayer(libero31);
        team3.addPlayer(setter31);
        team3.addPlayer(setter32);
        team3.addPlayer(libero32);

        team3.choosePlayersForTheGame();

        Team team4 = new Team ("Odlotowe agentki");

        Attacker attacker41 = new Attacker("Weronika", 90, 80, 75, 88);
        Attacker attacker42 = new Attacker("Olga", 82, 78, 74, 85);
        Setter setter41 = new Setter("Celina", 72, 70, 78, 65);
        Setter setter42 = new Setter("Liwia", 76, 67, 82, 70);
        Receiver receiver41 = new Receiver("Kalina", 67, 75, 74, 79);
        Receiver receiver42 = new Receiver("Sylwia", 60, 68, 65, 75);
        Receiver receiver43 = new Receiver("Dagmara", 69, 77, 73, 76);
        Receiver receiver44 = new Receiver("Marika", 65, 72, 69, 74);
        Blocker blocker41 = new Blocker("Bożena", 81, 70, 69, 72);
        Blocker blocker42 = new Blocker("Agnieszka", 84, 73, 70, 68);
        Blocker blocker43 = new Blocker("Kornelia", 87, 75, 71, 66);
        Blocker blocker44 = new Blocker("Edyta", 80, 71, 68, 64);
        Libero libero41 = new Libero("Wanda", 76, 78, 70, 85);
        Libero libero42 = new Libero("Otylia", 71, 79, 71, 89);

        team4.addPlayer(attacker41);
        team4.addPlayer(attacker42);
        team4.addPlayer(receiver41);
        team4.addPlayer(receiver42);
        team4.addPlayer(receiver43);
        team4.addPlayer(receiver44);
        team4.addPlayer(blocker41);
        team4.addPlayer(blocker42);
        team4.addPlayer(blocker43);
        team4.addPlayer(blocker44);
        team4.addPlayer(libero41);
        team4.addPlayer(setter41);
        team4.addPlayer(setter42);
        team4.addPlayer(libero42);


        team4.choosePlayersForTheGame();

        Team team5 = new Team ("ZMD Hybrydy");

        Attacker attacker51 = new Attacker("Patrycja", 84, 73, 80, 87);
        Attacker attacker52 = new Attacker("Gabriela", 86, 76, 78, 84);
        Setter setter51 = new Setter("Iga", 79, 69, 85, 70);
        Setter setter52 = new Setter("Tamara", 77, 68, 83, 72);
        Receiver receiver51 = new Receiver("Wiktoria", 64, 74, 66, 76);
        Receiver receiver52 = new Receiver("Justyna", 69, 77, 72, 80);
        Receiver receiver53 = new Receiver("Nina", 65, 75, 70, 77);
        Receiver receiver54 = new Receiver("Roksana", 68, 72, 71, 74);
        Blocker blocker51 = new Blocker("Aurelia", 86, 72, 71, 67);
        Blocker blocker52 = new Blocker("Jadwiga", 84, 74, 72, 66);
        Blocker blocker53 = new Blocker("Mariola", 88, 75, 70, 64);
        Blocker blocker54 = new Blocker("Kinga", 82, 70, 69, 65);
        Libero libero51 = new Libero("Renata", 73, 82, 68, 90);
        Libero libero52 = new Libero("Lidia", 75, 79, 70, 88);

        team5.addPlayer(attacker51);
        team5.addPlayer(attacker52);
        team5.addPlayer(receiver51);
        team5.addPlayer(receiver52);
        team5.addPlayer(receiver53);
        team5.addPlayer(receiver54);
        team5.addPlayer(blocker51);
        team5.addPlayer(blocker52);
        team5.addPlayer(blocker53);
        team5.addPlayer(blocker54);
        team5.addPlayer(libero51);
        team5.addPlayer(setter51);
        team5.addPlayer(setter52);
        team5.addPlayer(libero52);

        team5.choosePlayersForTheGame();


        Team team6 = new Team ("Pantery");

        Attacker attacker61 = new Attacker("Amelia", 92, 61, 85, 79);
        Attacker attacker62 = new Attacker("Julia", 70, 88, 63, 91);
        Setter setter61 = new Setter("Matylda", 85, 62, 90, 66);
        Setter setter62 = new Setter("Honorata", 69, 75, 70, 65);
        Receiver receiver61 = new Receiver("Dominika", 74, 63, 78, 82);
        Receiver receiver62 = new Receiver("Katarzyna", 90, 88, 84, 85);
        Receiver receiver63 = new Receiver("Brygida", 60, 68, 62, 73);
        Receiver receiver64 = new Receiver("Róża", 81, 70, 87, 64);
        Blocker blocker61 = new Blocker("Urszula", 95, 67, 65, 70);
        Blocker blocker62 = new Blocker("Aldona", 72, 60, 90, 63);
        Blocker blocker63 = new Blocker("Natalia", 87, 79, 69, 85);
        Blocker blocker64 = new Blocker("Halina", 75, 81, 60, 74);
        Libero libero61 = new Libero("Marianna", 64, 94, 70, 93);
        Libero libero62 = new Libero("Izolda", 78, 65, 68, 76);

        team6.addPlayer(attacker61);
        team6.addPlayer(attacker62);
        team6.addPlayer(receiver61);
        team6.addPlayer(receiver62);
        team6.addPlayer(receiver63);
        team6.addPlayer(receiver64);
        team6.addPlayer(blocker61);
        team6.addPlayer(blocker62);
        team6.addPlayer(blocker63);
        team6.addPlayer(blocker64);
        team6.addPlayer(libero61);
        team6.addPlayer(setter61);
        team6.addPlayer(setter62);
        team6.addPlayer(libero62);

        team6.choosePlayersForTheGame();

        Team team7 = new Team ("Spikers");

        Attacker attacker71 = new Attacker("Paulina", 91, 74, 89, 62);
        Attacker attacker72 = new Attacker("Joanna", 66, 81, 65, 87);
        Setter setter71 = new Setter("Rozalia", 79, 60, 92, 70);
        Setter setter72 = new Setter("Tamara", 65, 75, 66, 64);
        Receiver receiver71 = new Receiver("Alicja", 82, 63, 91, 85);
        Receiver receiver72 = new Receiver("Lucyna", 70, 80, 76, 67);
        Receiver receiver73 = new Receiver("Elwira", 60, 72, 63, 69);
        Receiver receiver74 = new Receiver("Sabina", 75, 90, 88, 74);
        Blocker blocker71 = new Blocker("Beata", 94, 60, 68, 72);
        Blocker blocker72 = new Blocker("Jolanta", 85, 77, 82, 66);
        Blocker blocker73 = new Blocker("Klara", 69, 89, 61, 73);
        Blocker blocker74 = new Blocker("Magda", 74, 67, 84, 78);
        Libero libero71 = new Libero("Teresa", 63, 93, 74, 91);
        Libero libero72 = new Libero("Renata", 79, 61, 65, 88);

        team7.addPlayer(attacker71);
        team7.addPlayer(attacker72);
        team7.addPlayer(receiver71);
        team7.addPlayer(receiver72);
        team7.addPlayer(receiver73);
        team7.addPlayer(receiver74);
        team7.addPlayer(blocker71);
        team7.addPlayer(blocker72);
        team7.addPlayer(blocker73);
        team7.addPlayer(blocker74);
        team7.addPlayer(libero71);
        team7.addPlayer(setter71);
        team7.addPlayer(setter72);
        team7.addPlayer(libero72);

        team7.choosePlayersForTheGame();

        Team team8 = new Team ("Storm Queens");

        Attacker attacker81 = new Attacker("Lidia", 95, 63, 88, 76);
        Attacker attacker82 = new Attacker("Magdalena", 70, 90, 60, 84);
        Setter setter81 = new Setter("Irena", 67, 79, 82, 69);
        Setter setter82 = new Setter("Nikola", 81, 60, 77, 72);
        Receiver receiver81 = new Receiver("Izabella", 66, 91, 85, 62);
        Receiver receiver82 = new Receiver("Jowita", 88, 70, 64, 87);
        Receiver receiver83 = new Receiver("Karolina", 60, 82, 68, 79);
        Receiver receiver84 = new Receiver("Tatiana", 72, 76, 75, 83);
        Blocker blocker81 = new Blocker("Halina", 90, 64, 81, 65);
        Blocker blocker82 = new Blocker("Grażyna", 85, 78, 70, 73);
        Blocker blocker83 = new Blocker("Aurelia", 78, 72, 63, 80);
        Blocker blocker84 = new Blocker("Jadwiga", 83, 68, 86, 74);
        Libero libero81 = new Libero("Oktawia", 65, 95, 71, 94);
        Libero libero82 = new Libero("Malwina", 77, 66, 66, 79);


        team8.addPlayer(attacker81);
        team8.addPlayer(attacker82);
        team8.addPlayer(receiver81);
        team8.addPlayer(receiver82);
        team8.addPlayer(receiver83);
        team8.addPlayer(receiver84);
        team8.addPlayer(blocker81);
        team8.addPlayer(blocker82);
        team8.addPlayer(blocker83);
        team8.addPlayer(blocker84);
        team8.addPlayer(libero81);
        team8.addPlayer(setter81);
        team8.addPlayer(setter82);
        team8.addPlayer(libero82);


        team8.choosePlayersForTheGame();


        /*
          Tworzymy turniej i dodajemy drużyny
         */
        VolleyballTournament volleyballTournament = new VolleyballTournament();
        volleyballTournament.addTeam(team1);
        volleyballTournament.addTeam(team2);
        volleyballTournament.addTeam(team3);
        volleyballTournament.addTeam(team4);
        volleyballTournament.addTeam(team5);
        volleyballTournament.addTeam(team6);
        volleyballTournament.addTeam(team7);
        volleyballTournament.addTeam(team8);
        volleyballTournament.startTournament();



    }
}
