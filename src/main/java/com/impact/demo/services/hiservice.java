package com.impact.demo.services;
import com.impact.demo.constants.democonstants;

public class hiservice {
    public hiservice (){
        democonstants Democonstants = new democonstants();
    }
    public String sayhi(){
        return democonstants.greetings;
    }
}
