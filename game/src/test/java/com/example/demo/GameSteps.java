package com.example.demo;

import com.example.demo.Game;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
//import org.junit.Before;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;
import org.mockito.MockitoAnnotations;
import io.cucumber.java.Before;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Random;
import java.util.Scanner;

import static org.mockito.Mockito.when;
@RunWith(MockitoJUnitRunner.class)

public class GameSteps {
    public static final int OPTION_ROCK = 0;
    public static final int OPTION_PAPER = 1;
    public static final int OPTION_SCISSORS = 2;
    @InjectMocks
    private Game game;
    @Mock
    Random random;
    @Mock
    Scanner scanner;

    private ByteArrayOutputStream out;
    @Before
    public void setUp(){
        MockitoAnnotations.initMocks(this);
        out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));
    }

    @Given("the user will choose {string}")
    public void theUserWillChoose(String userSelection) {
        MockitoAnnotations.initMocks(this);
        when(scanner.nextLine()).thenReturn(userSelection).thenReturn("Quit");

        //throw new PendingException();
    }

    @And("the computer will choose {string}")
    public void theComputerWillChoose(String computerSelection) {
        int selection = 0;
        if ("scissors".equals(computerSelection)){
             selection = OPTION_SCISSORS;
        }
        if ("rock".equals(computerSelection)){
            selection = OPTION_ROCK;
        }
        if ("paper".equals(computerSelection)){
            selection = OPTION_PAPER;
        }
        when(random.nextInt(3)).thenReturn(selection);
    }

    @When("the play")
    public void thePlay() {
        game.play();



    }

    @Then("the user wins")
    public void theUserWins() {

        Assert.assertTrue(out.toString().contains("wins:1"));

    }
    @And("the user lose")
    public void theUserLose() {
        Assert.assertTrue(out.toString().contains("loses:1"));

    }
    @And("the user tie")
    public void theUserTie() {
        Assert.assertTrue(out.toString().contains("ties:1"));
    }

    @Then("verify that the computer chose {string}")
    public void verifyThatTheComputerChose(String computerSelection) {
        Assert.assertTrue(out.toString().contains("Computer chose " + computerSelection));

    }
}

