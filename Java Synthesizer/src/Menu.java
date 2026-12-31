import java.util.Scanner;

import com.jsyn.Synthesizer;
import com.jsyn.unitgen.LineOut;

public class Menu implements Runnable {
    private PolySynth polySynth;
    private Synthesizer synth;
    private LineOut lineOut;
    private Scanner scanner;
    private ArpeggioList arpList;
    public Menu(PolySynth polySynth, Synthesizer synth, LineOut lineOut)
    {
        scanner = new Scanner(System.in);
        arpList = new ArpeggioList();
        this.polySynth = polySynth;
        this.synth = synth;
        this.lineOut = lineOut;
    }

    @Override
    public void run()
    {
        boolean running = true;
        while(running)
        {
            System.out.println("=============Synthesizer Menu=============");
            System.out.println(
                "1. Carrier Oscillator \n" +
                "2. Vibrato \n" +
                "3. Tremolo \n" +
                "4. Envelope \n" +
                "5. Create an Arpeggio \n" +
                "6. Play an Arpeggio \n" + 
                "7. Exit Menu"
            );
            System.out.print("Selection: ");
            int choice = scanner.nextInt();

            switch(choice)
            {
                case 1:
                    carrierMenu(polySynth);
                    break;
                case 2:
                    vibratoMenu(polySynth);
                    break;
                case 3:
                    tremoloMenu(polySynth);
                    break;
                case 4:
                    envelopeMenu(polySynth);
                    break;
                case 5:
                    Arpeggio arpeggio = createArpeggio();
                    if(arpeggio != null)
                    {
                        arpList.add(arpeggio);
                        arpeggio.preview();
                    }
                    break;
                case 6:
                    arpeggioMenu();
                    break;
                case 7:
                    running = false;
                    System.out.println("Returning to Synth...");
                    break;
                default:
                    System.out.println("Invalid input. Please try again");
            }
        }
    }

    public void carrierMenu(PolySynth polySynth)
    {
        System.out.println("======CARRIER OSCILLATOR======");
        OscillatorStorage selected = chooseOscillator();

        if(selected != null)
        {
            polySynth.setCarrierTypes(selected);
            System.out.println("Change Carrier Oscillator to " + selected);
        }
    }

    public void vibratoMenu(PolySynth polySynth)
    {
        boolean running = true;
        while(running)
        {
            System.out.println("=========VIBRATO=========");
            System.out.println(
                "What would you like to alter? \n" +
                "1. The Oscillator \n" +
                "2. The Depth of Vibrato \n" +
                "3. The Rate of Vibrato \n" +
                "4. Return to Menu");
            System.out.print("Selected: ");
            int choice = scanner.nextInt();
            switch(choice)
            {
            case 1:
                OscillatorStorage selected = chooseOscillator();
                if(selected != null)
                {
                    polySynth.setVibratoTypes(selected);
                }
                break;
            case 2:
                System.out.print("New Vibrato Depth: ");
                double newDepth = scanner.nextDouble();
                updateSetting(() ->
                    polySynth.setVibratoDepths(newDepth)
                );
                break;
            case 3:
                System.out.print("New Vibrato Depth: ");
                double newRate = scanner.nextDouble();
                updateSetting(() ->
                    polySynth.setVibratoRates(newRate)
                );
                break;
            case 4:
                running = false;
                System.out.println("Returning to Menu...");
                break;
            default:
                System.out.println("Invalid Input");
            }
        }
    }

    public void tremoloMenu(PolySynth polySynth)
    {
        boolean running = true;
        while(running)
        {
            System.out.println("==========TREMOLO==========)");
            System.out.println(
                "What would you like to alter? \n" +
                "1. The Oscillator \n" +
                "2. The Depth of Tremolo \n" +
                "3. The Rate of Tremolo \n" +
                "4. Return");
            System.out.print("Selected: ");
            int choice = scanner.nextInt();
           
            switch(choice)
            {
                case 1:
                    OscillatorStorage selected = chooseOscillator();
                    if(selected != null)
                    {
                        polySynth.setTremoloTypes(selected);
                    }
                    break;
                case 2:
                    System.out.print("New Tremolo Depth: ");
                    double newDepth = scanner.nextDouble();
                    updateSetting(() ->
                        polySynth.setTremoloDepths(newDepth)
                    );
                    break;
                case 3:
                    System.out.print("New Tremolo Rate: ");
                    double newRate = scanner.nextDouble();
                    updateSetting(() ->
                        polySynth.setTremoloRates(newRate)
                    );
                    break;
                case 4:
                    running = false;
                    System.out.println("Returning to Menu...");
                    break;
                default:
                    System.out.println("Invalid Input");
            }
        }
    }

    public void envelopeMenu(PolySynth polySynth)
    {
        boolean running = true;
        while(running)
        {
            System.out.println("=========ENVELOPE========");
            System.out.println(
                "What do you wish to adjust: \n" +
                "1. Delay \n" +
                "2. Attack \n" +
                "3. Hold \n" +
                "4. Decay \n" +
                "5. Sustain \n" +
                "6. Release \n" +
                "7. Maximum Volume \n" +
                "8. Return to Menu");
            System.out.print("Selected: ");
            int choice = scanner.nextInt();
            switch(choice)
            {
                case 1:
                    System.out.print("New Delay: ");
                    double newDelay = scanner.nextDouble();
                    updateSetting(() ->
                        polySynth.setEnvelopeDelay(newDelay)
                    );
                    break;
                case 2:
                    System.out.print("New Attack: ");
                    double newAttack = scanner.nextDouble();
                    updateSetting(() ->
                        polySynth.setEnvelopeAttack(newAttack)
                    );    
                    break;
                case 3:
                    System.out.print("New Hold: ");
                    double newHold = scanner.nextDouble();
                    updateSetting(() ->
                        polySynth.setEnvelopeHold(newHold)
                    );
                    break;
                case 4:
                    System.out.print("New Decay: ");
                    double newDecay = scanner.nextDouble();
                    updateSetting(() ->
                        polySynth.setEnvelopeDecay(newDecay)
                    );
                    break;
                case 5:
                    System.out.print("New Sustain: ");
                    double newSustain = scanner.nextDouble();
                    updateSetting(() ->
                        polySynth.setEnvelopeSustain(newSustain)
                    );
                    break;
                case 6:
                    System.out.print("New Release: ");
                    double newRelease = scanner.nextDouble();
                    updateSetting(() ->
                        polySynth.setEnvelopeRelease(newRelease)
                    );
                    break;
                case 7:
                    System.out.print("New Max Volume: ");
                    double newAmp = scanner.nextDouble();
                    updateSetting(() ->
                        polySynth.setEnvelopeAmplitude(newAmp)
                    );
                case 8:
                    running = false;
                    System.out.println("Returning to Menu...");
                    break;
                default:
                    System.out.println("Invalid Input");
            }
        }
    }

    private OscillatorStorage chooseOscillator()
    {
        OscillatorStorage[] types = OscillatorStorage.values();
        System.out.println("Select Oscillator");
        System.out.println("0. Cancel");
        for(int i = 1; i <= types.length; i++)
        {
            System.out.println(i + ". " + types[i - 1]);
        }
        System.out.print("Selected: ");
        int choice = scanner.nextInt();

        if(choice == 0)
        {
            System.out.println("Cancelled");
            return null;
        }

        if(choice < 1 || choice > types.length + 1)
        {
            System.out.println("Invalid Input");
            return null;
        }

        return types[choice - 1];
    }

    private void updateSetting(Runnable operation) 
    {
        try {
            operation.run();
            System.out.println("Setting updated.");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid setting: " + e.getMessage());
        }
    }

    public Arpeggio createArpeggio()
    {
            System.out.println("=======Arpeggio=======");

            System.out.print("Step Duration: ");
            double step = scanner.nextDouble();

            System.out.print("Note Duration: ");
            double note = scanner.nextDouble();

            System.out.print("Amount: ");
            int amount = scanner.nextInt();

            System.out.print("Frequency: ");
            double freq = chooseNote();

            if(freq == 0.0)
            {
                return null;
            }

            ArpeggioStorage type = chooseArpType();

            if(type == null)
            {
                return null;
            }

            System.out.print("Name (no spaces): ");
            String name = scanner.next();

            System.out.println("Creating arpeggio...");
            return new Arpeggio(synth, lineOut, name, step, note, amount, freq, type);
    }

    private double chooseNote()
    {
        NotesStorage[] notes = NotesStorage.values();
        for(int i = 0; i < notes.length; i++)
        {
            System.out.println(i + 1 + ". " + notes[i]);
        }
        System.out.print("Selected: ");
        int choice = scanner.nextInt();

                if(choice == 0)
        {
            System.out.println("Cancelled");
            return 0.0;
        }

        if(choice < 1 || choice > notes.length)
        {
            System.out.println("Invalid Input");
            return 0.0;
        }

        return NotesFactory.assignFrequency(notes[choice - 1]);
    }

    private ArpeggioStorage chooseArpType()
    {
        ArpeggioStorage[] types = ArpeggioStorage.values();
        System.out.println("Select Arpeggio");
        for(int i = 1; i <= types.length; i++)
        {
            System.out.println(i + ". " + types[i - 1]);
        }
        System.out.print("Selected: ");
        int choice = scanner.nextInt();

        if(choice < 1 || choice > types.length)
        {
            System.out.println("Invalid Input");
            return null;
        }

        return types[choice - 1];
    }

    public void arpeggioMenu()
    {
        int choice;
        arpList.print();
        System.out.println("Selection: ");
        choice = scanner.nextInt();
        if(choice - 1 > arpList.getLength())
        {
            System.out.println("\"Error: choice must be between 1 and " + arpList.getLength());
            return;
        } 
        int option;
        System.out.println(
            "1. Play \n" +
            "2. Stop \n" +
            "3. Reverse \n " +
            "4. Remove \n" +
            "5. Change Oscillator \n" +
            "6. Change Vibrato \n" +
            "7. Change Tremolo \n" +
            "8. Change Envelope \n " +
            "9. Play All \n" +
            "10. Stop All \n" +
            "11. Return to Menu"
        );
        System.out.println("Selection: ");
        option = scanner.nextInt();
        switch(option)
        {
            case 1:
                arpList.start(choice - 1);
                break;
            case 2:
                arpList.stop(choice - 1);
                break;
            case 3:
                arpList.reverse(choice - 1);
                break;
            case 4:
                arpList.remove(arpList.get(choice - 1));
                System.out.println(arpList.get(choice - 1).getName() + " removed");
                break;
            case 5:
                carrierMenu(arpList.get(choice - 1).getPolySynth());
                break;
            case 6:
                vibratoMenu(arpList.get(choice - 1).getPolySynth());
                break;
            case 7:
                tremoloMenu(arpList.get(choice - 1).getPolySynth());
                break;
            case 8:
                envelopeMenu(arpList.get(choice - 1).getPolySynth());
                break;
            case 9:
                arpList.startAll();
                break;
            case 10:
                arpList.stopAll();
            case 11:
                System.out.println("Returning to Menu...");
                break;
            default:
                System.out.println("Invalid Input");
        }
    }
}

