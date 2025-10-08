package me.code.inheritance_polymorphism;

import java.util.Date;

// En klass för att representera alla typer av sport-matcher: fotboll, skidor, tennis m.m
// Den ska ge grunden för alla sporter
public class Match {

    // Dessa fält är egenskaper som ALLA sporter har
    // Men vi kan inte definiera så mycket mer än dem
    // för att alla sporter fungerar olika
    protected Date startTime;
    protected Date endTime;

    // En funktion för att presentera statistiken för matchen
    // Den kan dock inte implementeras här eftersom statistiken
    // skiljer sig från sport till sport
    // Därför använder vi polymorphism för att overrida den
    public void displayMatchStatistics() {}
}
