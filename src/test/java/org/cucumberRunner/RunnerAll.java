package org.cucumberRunner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features = "C:\\Users\\dell\\eclipse-workspace\\n\\Cucumber\\src\\test\\resources\\Feature",
glue = "org.stepdefinition")

public class RunnerAll {
	
	
}
