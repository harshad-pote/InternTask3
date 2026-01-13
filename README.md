Task 3 : Snake game using java

Project Structure
To keep it organized, you can build this in a single file or split it. Here is the logical breakdown:
GameFrame: The window (JFrame) that holds the game.
GamePanel: Where the actual game happens (drawing, movement, and logic).
Key Learning Outcomes Explained
Game Loop: Unlike standard apps, games need to update constantly. We use the javax.swing.Timer to trigger the actionPerformed method every 75ms.
Coordinate System: Java's coordinate system starts at (0,0) in the top-left corner. Moving "Up" means subtracting from the Y-axis.
Collision Detection: We check if the snake's head coordinates (x[0], y[0]) match the coordinates of an apple or any part of the snake's own body.
