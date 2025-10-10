public class GameEngine {
    private static final int MAX_ATTEMPTS = 10;

    private final int min;
    private final int max;
    private int target;
    private int attempts;
    private boolean gameWon;
//<<<<<<< HEAD
    private boolean userQuit;
//=======
    private boolean gameOver;
//>>>>>>> 45aa640 (Add maxAttempts constant and game over state)

    public GameEngine(int min, int max) {
        this.min = min;
        this.max = max;
        this.attempts = 0;
        this.gameWon = false;
//<<<<<<< HEAD
        this.userQuit = false;
//=======
        this.gameOver = false;
//>>>>>>> 45aa640 (Add maxAttempts constant and game over state)
        reset();
    }

    public GuessResult makeGuess(int guess) {
        // Check if user wants to quit (negative number)
    	// quit (no attempts)
        if (guess < 0) {
            userQuit = true;
            return new GuessResult(false, "Exiting game...", attempts);
        }

        if (gameOver) {
        	return new GuessResult (false, "Game Over! You've used all "
        			+ MAX_ATTEMPTS + " attepts. The number was " + target + ".", attempts);
        }
        
        // normal guess
        //
        attempts++;
        
        // win does NOT set gameOver (per tests)
        if (guess == target) {
            gameWon = true;
            return new GuessResult(true, "Correct! You guessed it in " + attempts + " attempts.", attempts);
        }
        
        // remaining attempts after this miss
        int remaining = MAX_ATTEMPTS - attempts;
        
        // if no attempts left, end game now
        if (remaining <= 0) {
            gameOver = true;
            return new GuessResult(
                false,
                "Game Over! You've used all " + MAX_ATTEMPTS + " attempts. The number was " + target + ".",
                attempts
            );
        }
        
        //high/low with remaining attempts noted
        //
        GuessResult result;
        if (guess < target) {
        	result = new GuessResult(false, "Too low! Try a higher number.", attempts);
        } else {
        	result = new GuessResult(false, "Too high! Try a lower number.", attempts);
        }
        
        result.setRemainingAttempts(remaining);
        return result; 
    }

    public void reset() {
        target = Utils.randomInt(min, max);
        attempts = 0;
        gameWon = false;
        userQuit = false;
        gameOver = false;
    }

    public boolean isGameWon() {
        return gameWon;
    }

//<<<<<<< HEAD
    public boolean hasUserQuit() {
        return userQuit; 
    }
//=======
    public boolean isGameOver() {
        return gameOver;
//>>>>>>> 45aa640 (Add maxAttempts constant and game over state)
    }

    public int getAttempts() {
        return attempts;
    }

    public int getMaxAttempts() {
        return MAX_ATTEMPTS;
    }

    public int getMin() {
        return min;
    }

    public int getMax() {
        return max;
    }

    // For testing purposes only
    protected void setTarget(int target) {
        this.target = target;
    }

    protected int getTarget() {
        return target;
    }
}
