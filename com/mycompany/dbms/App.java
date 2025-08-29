
package com.mycompany.dbms;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.shape.Rectangle;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;
import java.sql.*;
import java.util.logging.Logger;
import javafx.animation.KeyValue;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;

public class App extends Application {
    String un;
    int p;
    Button bbb1=new Button("SUBMIT");
    Button BBB1=new Button("PLACE ORDER");
    TextField Tau1=new TextField();
    TextField Tau2=new TextField();
    TextField Tau3=new TextField();
    TextField Tau4=new TextField();
    TextField Tau5=new TextField();
    TextField TAu1=new TextField();
    TextField TAu2=new TextField();
    TextField TAu3=new TextField();
       
    public VBox CreateVbox()
       {
       
        VBox v1=new VBox();
        Label lu1=new Label("           NAME:");
        Label lu2=new Label("            Age:");
        Label lu3=new Label("   Health Issue:");
        Label lu4=new Label("Appoinment Date:");
        Label lu5=new Label("           Time:");
       
        HBox Hu1=new HBox();
        Hu1.getChildren().addAll(lu1,Tau1);
        Hu1.setSpacing(13);
        HBox Hu2=new HBox();
        Hu2.getChildren().addAll(lu2,Tau2);
        Hu2.setSpacing(13);
        HBox Hu3=new HBox();
        Hu3.getChildren().addAll(lu3,Tau3);
        Hu3.setSpacing(13);
        HBox Hu4=new HBox();
        Hu4.getChildren().addAll(lu4,Tau4);
        Hu4.setSpacing(13);
        HBox Hu5=new HBox();
        Hu5.getChildren().addAll(lu5,Tau5);
        Hu5.setSpacing(13);
        v1.getChildren().addAll(Hu1,Hu2,Hu3,Hu4,Hu5,bbb1);
        v1.setAlignment(Pos.CENTER);
        v1.setSpacing(20);
        return v1;
         }
         public VBox CreateVbox1()
       {
       
        VBox v1=new VBox();
        Label lu1=new Label("    NAME:");
        Label lu2=new Label(" Address:");
        Label lu3=new Label("Medicine:");
       
        HBox Hu1=new HBox();
        Hu1.getChildren().addAll(lu1,TAu1);
        Hu1.setSpacing(13);
        HBox Hu2=new HBox();
        Hu2.getChildren().addAll(lu2,TAu2);
        Hu2.setSpacing(13);
        HBox Hu3=new HBox();
        Hu3.getChildren().addAll(lu3,TAu3);
        Hu3.setSpacing(13);
        v1.getChildren().addAll(Hu1,Hu2,Hu3,BBB1);
        v1.setAlignment(Pos.CENTER);
        v1.setSpacing(20);
        return v1;
         }
   
    @Override
    public void start(Stage stage)
    {
        //home page
       VBox v1=new VBox();
       Label l1=new Label("ONLINE MEDICAL BOOKING SYSTEM");
       l1.setStyle("-fx-font-weight: bold; -fx-font-size: 20px; -fx-text-fill: green;");
       l1.setMinWidth(100);
       l1.setMinHeight(100);
       Button b1=new Button("USER login");
       Button b2=new Button("ADMINISTRATOR login");
       v1.getChildren().addAll(l1,b1,b2);
       v1.setAlignment(Pos.CENTER);
       v1.setSpacing(12);
       Scene s1=new Scene(v1,600,600);
       v1.setStyle("-fx-background-color:grey");
       stage.setScene(s1);
       stage.show();
       //USER MODULE SIGN UP OR LOGIN
       Label L1=new Label("LOGIN or SIGN UP");
       L1.setStyle("-fx-font-weight: bold; -fx-font-size: 20px; -fx-text-fill: green;");
       Button B1=new Button("LOGIN");
       Button B2=new Button("SIGN UP");
       Button B3=new Button("Back");
       VBox V1=new VBox();
       HBox H1=new HBox();
       H1.getChildren().addAll(B1,B2);
       H1.setAlignment(Pos.CENTER);
       H1.setSpacing(17);
       V1.getChildren().addAll(L1,H1,B3);
       V1.setAlignment(Pos.CENTER);
       V1.setSpacing(20);
       V1.setStyle("-fx-background-color:grey");
       Scene s6=new Scene(V1,600,600);
       // User module for already logined user
       Label l41=new Label("USER LOGIN");
       Label l42=new Label("USER ID:");
       Label l43=new Label("PASSWORD:");
       l41.setStyle("-fx-font-weight: bold; -fx-font-size: 20px; -fx-text-fill: green;");
       l42.setStyle("-fx-font-weight: bold; -fx-font-size: 17px; -fx-text-fill: green;");
       l43.setStyle("-fx-font-weight: bold; -fx-font-size: 17px; -fx-text-fill: green;");
       TextField tU1=new TextField();
       PasswordField tU2=new PasswordField();
       Button bU31=new Button("SUBMIT");
       Button bU32=new Button("Back");
       VBox vU3=new VBox();
       HBox hU1=new HBox();
       hU1.setAlignment(Pos.CENTER);
       HBox hU2=new HBox();
       hU2.setAlignment(Pos.CENTER);
       hU1.getChildren().addAll(l42,tU1);
       hU2.getChildren().addAll(l43,tU2);
       vU3.getChildren().addAll(l41,hU1,hU2,bU31,bU32);
       vU3.setAlignment(Pos.CENTER);
       vU3.setSpacing(10);
       vU3.setStyle("-fx-background-color:grey");
       Scene s4=new Scene(vU3,600,600);
       //user module for signing up
       Label lu41=new Label("SIGN UP");
       Label lu42=new Label(" USER ID:");
       Label lu43=new Label("PASSWORD:");
       lu41.setStyle("-fx-font-weight: bold; -fx-font-size: 20px; -fx-text-fill: green;");
       lu42.setStyle("-fx-font-weight: bold; -fx-font-size: 17px; -fx-text-fill: green;");
       lu43.setStyle("-fx-font-weight: bold; -fx-font-size: 17px; -fx-text-fill: green;");
       TextField tu1=new TextField();
       PasswordField tu2=new PasswordField();
       tu2.setPromptText("set a STRONG password");
       Button bu31=new Button("SUBMIT");
       Button bu32=new Button("Back");
       VBox vu3=new VBox();
       HBox hu1=new HBox();
       hu1.setAlignment(Pos.CENTER);
       HBox hu2=new HBox();
       hu2.setAlignment(Pos.CENTER);
       hu1.getChildren().addAll(lu42,tu1);
       hu2.getChildren().addAll(lu43,tu2);
       vu3.getChildren().addAll(lu41,hu1,hu2,bu31,bu32);
       vu3.setAlignment(Pos.CENTER);
       vu3.setSpacing(10);
       vu3.setStyle("-fx-background-color:grey");
       Scene s5=new Scene(vu3,600,600);
       //user module after login
        VBox vv1=new VBox();
        Button u1=new Button("BOOK AN APPOINMENT");
        Button u2=new Button("ORDER FOR MEDICINE");
        Button u3=new Button("MY ORDERS and MY APPOINMENTS");
        Button u4=new Button("Log OUT");
        HBox u5=new HBox();
        u5.getChildren().addAll(u1,u2,u3,u4);
        u5.setSpacing(14);
        vv1.getChildren().addAll(u5,CreateVbox());
        Scene Su=new Scene(vv1,600,600);
       Label l31=new Label("ADMINISTRATOR LOGIN");
       Label l32=new Label(" AdminID:");
       Label l33=new Label("Password:");
       l31.setStyle("-fx-font-weight: bold; -fx-font-size: 20px; -fx-text-fill: green;");
       l32.setStyle("-fx-font-weight: bold; -fx-font-size: 17px; -fx-text-fill: green;");
       l33.setStyle("-fx-font-weight: bold; -fx-font-size: 17px; -fx-text-fill: green;");
       TextField t1=new TextField();
       PasswordField t2=new PasswordField();
       Button b31=new Button("SUBMIT");
       Button b32=new Button("Back");
       VBox v3=new VBox();
       HBox h1=new HBox();
       h1.setAlignment(Pos.CENTER);
       HBox h2=new HBox();
       h2.setAlignment(Pos.CENTER);
       h1.getChildren().addAll(l32,t1);
       h2.getChildren().addAll(l33,t2);
       v3.getChildren().addAll(l31,h1,h2,b31,b32);
       v3.setAlignment(Pos.CENTER);
       v3.setSpacing(10);
       v3.setStyle("-fx-background-color:grey");
       Scene s3=new Scene(v3,600,600);
       //Administrator module Accessed page
       VBox av=new VBox();
       Label al1=new Label("MEDICAL ADMINISTRATION");
       al1.setStyle("-fx-font-weight: bold; -fx-font-size: 20px; -fx-text-fill: green;");
       HBox ah=new HBox();
       Label al2=new Label("Enter User Name:");
        al2.setStyle("-fx-font-weight: bold; -fx-font-size: 17px; -fx-text-fill: green;");
       Button ab=new Button("Enter");
       BorderPane bp1=new BorderPane();
       Button asb=new Button("LogOut");
       bp1.setLeft(asb);
       TextField at=new TextField();
       ah.getChildren().addAll(bp1,al2,at,ab);
       ah.setAlignment(Pos.CENTER);
       ah.setSpacing(5);
       av.getChildren().addAll(al1,ah);
       av.setAlignment(Pos.CENTER);
       av.setSpacing(10);
       Button aab1=new Button("Clear Appoinment");
       Button aab2=new Button("Clear Order");
       Button aab3=new Button("Delete User");
       Scene as=new Scene(av,600,600);
       //goto user login or sign up page
       EventHandler<ActionEvent> e1=new EventHandler<ActionEvent>()
       {
         public void handle(ActionEvent e)
         {
             stage.setScene(s6);
         }
       };
        b1.setOnAction(e1);
       //goto user sign up page
       EventHandler<ActionEvent> sign=new EventHandler<ActionEvent>()
       {
         public void handle(ActionEvent e)
         {
             stage.setScene(s5);
         }
       };
       B2.setOnAction(sign);
       //go back to user log or sig page
       EventHandler<ActionEvent> sigB=new EventHandler<ActionEvent>()
       {
         public void handle(ActionEvent e)
         {
             stage.setScene(s6);
         }
       };
       bu32.setOnAction(sigB);
       //goto user Login up page
       EventHandler<ActionEvent> log=new EventHandler<ActionEvent>()
       {
         public void handle(ActionEvent e)
         {
             stage.setScene(s4);
         }
       };
       B1.setOnAction(log);
       //go back to user log or sig page
       EventHandler<ActionEvent> logB=new EventHandler<ActionEvent>()
       {
         public void handle(ActionEvent e)
         {
             stage.setScene(s6);
         }
       };
       bU32.setOnAction(logB);
       //goto administrator login page
        EventHandler<ActionEvent> e3=new EventHandler<ActionEvent>()
       {
         public void handle(ActionEvent e)
         {
             stage.setScene(s3);
         }
       };
       b2.setOnAction(e3);
       //goback to home from user login or sign
       EventHandler<ActionEvent> e2;
        e2 = new EventHandler<ActionEvent>()
        {
            public void handle(ActionEvent e)
            {
                stage.setScene(s1);
            }
        };
       B3.setOnAction(e2);
       //user page after log in or sign up
        EventHandler<ActionEvent> USL;
        USL = new EventHandler<ActionEvent>()
        {
            public void handle(ActionEvent e)
            {
                if(tU1.getText().isEmpty()|| tU2.getText().isEmpty())
                {
                StackPane sp=new StackPane();
                Text tt=new Text("ENTER ALL THE DETAILS");
                tt.setStyle("-fx-font-size:15px;");
                tt.setFill(javafx.scene.paint.Color.RED);
                sp.getChildren().addAll(new Rectangle(200,50,Color.WHITE),tt);
                //Timeline tl=new Timeline(new KeyFrame(Duration.ZERO, e1-   >{vU3.getChildren().add(sp);}),new KeyFrame(Duration.seconds(1),e1->{vU3.getChildren().remove(sp);}));
                //tl.play();
                tU1.setText("");
                tU2.setText("");
                }
               
                else
                {
                String url = "jdbc:mysql://localhost/db";
                String username = "root";
                String password = "j1a2n3a4";

               try (Connection connection = DriverManager.getConnection(url, username, password)) {
                  // Assuming you have a table named 'users' with columns 'username' and 'password'
                  String query = "SELECT * FROM login WHERE user_name = ? AND password    = ?";
                try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
                preparedStatement.setString(1, tU1.getText());
                preparedStatement.setString(2, tU2.getText());

                try (ResultSet resultSet = preparedStatement.executeQuery()) {
                    if (resultSet.next()) {
                         stage.setScene(Su);
                         un=tU1.getText();
                         p=Integer.parseInt(tU2.getText());
                    } else {
                StackPane sp=new StackPane();
                Text tt=new Text("Invalid User name or Password");
                tt.setStyle("-fx-font-size:15px;");
                tt.setFill(javafx.scene.paint.Color.RED);
                sp.getChildren().addAll(new Rectangle(240,50,Color.WHITE),tt);
                Timeline tl=new Timeline(new KeyFrame(Duration.ZERO, e1->{vU3.getChildren().add(sp);}),new KeyFrame(Duration.seconds(1),e1->{vU3.getChildren().remove(sp);}));
                tl.play();
                tU1.setText("");
                tU2.setText("");
                    }
                }
            }
        } catch (Exception e1) {
            e1.printStackTrace();
        }
                } }
        };
       bU31.setOnAction(USL);
       EventHandler<ActionEvent> uSL;
        uSL = new EventHandler<ActionEvent>()
        {
            public void handle(ActionEvent e)
            {
                String url = "jdbc:mysql://localhost/db";
                String username = "root";
                String password = "j1a2n3a4";
                if(tu1.getText().isEmpty()|| tu2.getText().isEmpty())
                {
                StackPane sp=new StackPane();
                Text tt=new Text("ENTER ALL THE DETAILS");
                tt.setStyle("-fx-font-size: 15px;");
                tt.setFill(javafx.scene.paint.Color.RED);
                sp.getChildren().addAll(new Rectangle(200,50,Color.WHITE),tt);
                Timeline tl=new Timeline(new KeyFrame(Duration.ZERO, e1->{vu3.getChildren().add(sp);}),new KeyFrame(Duration.seconds(1),e1->{vu3.getChildren().remove(sp);}));
                tl.play(); 
                tu1.setText("");
                tu2.setText("");
                }
               
                else
                {try (Connection connection = DriverManager.getConnection(url, username, password)) {
            // Assuming you have a table named 'users' with a 'username' column
                String query = "SELECT * FROM login WHERE user_name = ?";
                try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
                 preparedStatement.setString(1,tu1.getText());

                try (ResultSet resultSet = preparedStatement.executeQuery()) {
                    if (resultSet.next()) {
                StackPane sp=new StackPane();
                Text tt=new Text("User name not available");
                tt.setStyle("-fx-font-size: 15px;");
                tt.setFill(javafx.scene.paint.Color.RED);
                sp.getChildren().addAll(new Rectangle(240,50,Color.WHITE),tt);
                Timeline tl=new Timeline(new KeyFrame(Duration.ZERO, e1->{vu3.getChildren().add(sp);}),new KeyFrame(Duration.seconds(1),e1->{vu3.getChildren().remove(sp);}));
                tl.play();  
                tu1.setText("");
                tu2.setText("");
                    } else {
                         stage.setScene(Su);
                         String ss=tu1.getText();
                         int ii=Integer.parseInt(tu2.getText());
                         un=ss;
                         p=ii;
                         try {
            // Establish the connection to MySQL database
            Connection connection1 = DriverManager.getConnection(url, username, password);

            // SQL query to insert data into the table
            String sql = "INSERT INTO login (user_name, password) VALUES (?, ?)";

            // Create a PreparedStatement object to execute the SQL query
            PreparedStatement statement = connection1.prepareStatement(sql);
           
            // Set values for the parameters
            statement.setString(1, tu1.getText());
            statement.setInt(2,Integer.parseInt( tu2.getText()));
           

            // Execute the SQL query to insert data
            int rowsInserted = statement.executeUpdate();
            stage.setScene(Su);
            if (rowsInserted > 0) {
                System.out.println("A new row has been inserted successfully.");
            }

        } catch (SQLException e1) {
            e1.printStackTrace();
        }
                    }
                }
            }
          } catch (Exception e2) {
            e2.printStackTrace();
        }
      }  
            }};
         bu31.setOnAction(uSL);
       //Return to login or sign up page from user page
       EventHandler<ActionEvent> uReturn=new EventHandler<ActionEvent>()
       {
         public void handle(ActionEvent e)
         {
             stage.setScene(s6);
         }
       };
       u4.setOnAction(uReturn);
   
       //goback to home from Administrator login
       EventHandler<ActionEvent> e4=new EventHandler<ActionEvent>()
       {
         public void handle(ActionEvent e)
         {
             stage.setScene(s1);
         }
       };
       b32.setOnAction(e4);
       //user page book an appoinment buttom
       EventHandler<ActionEvent> e5=new EventHandler<ActionEvent>()
       {
         public void handle(ActionEvent e)
         {
             vv1.getChildren().clear();
            vv1.getChildren().addAll(u5,CreateVbox());
         }
       };
       u1.setOnAction(e5);
       
       EventHandler<ActionEvent> e6=new EventHandler<ActionEvent>()
       {
         public void handle(ActionEvent e)
         {
             vv1.getChildren().clear();
            vv1.getChildren().addAll(u5,CreateVbox1());
         }
       };
       u2.setOnAction(e6);      
       EventHandler<ActionEvent> dis=new EventHandler<ActionEvent>()
       {
         public void handle(ActionEvent e)
         {
              vv1.getChildren().clear();
              String url = "jdbc:mysql://localhost/db";
        String username ="root";
        String password = "j1a2n3a4";

        try (Connection connection = DriverManager.getConnection(url, username, password)) {
           
            String query = "SELECT * FROM login WHERE user_name = ? AND password = ?";
            try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
                preparedStatement.setString(1, un);
                preparedStatement.setString(2, Integer.toString(p));

                try (ResultSet re = preparedStatement.executeQuery()) {
                    if (re.next()) {
                        // Accessing data from the matched row
                        Label L1=new Label("Patient name:");
                        Label l1=new Label(re.getString("Name"));
                        Label L2=new Label("Age:");
                        Label l2=new Label(Integer.toString(re.getInt("Age")));
                        Label L3=new Label("Health Issue:");
                        Label l3=new Label(re.getString("Health_issue"));
                        Label L4=new Label("Appoinment Date:");
                        Label l4=new Label(re.getString("date"));
                        Label L5=new Label("Appoinment Time:");
                        Label l5=new Label(re.getString("time"));
                        Label L6=new Label("Name:");
                        Label l6=new Label(re.getString("Med_name"));
                        Label L7=new Label("Address:");
                        Label l7=new Label(re.getString("Address"));
                        Label L8=new Label("Ordered medicine:");
                        Label l8=new Label(re.getString("Medicine"));
                        GridPane gp=new GridPane();
                        gp.addRow(0,L1,l1);
                        gp.addRow(1,L2,l2);
                        gp.addRow(2,L3,l3);
                        gp.addRow(3,L4,l4);
                        gp.addRow(4,L5,l5);
                        gp.setVgap(5);
                        gp.setHgap(5);
                         GridPane gp1=new GridPane();
                        gp1.addRow(0,L6,l6);
                        gp1.addRow(1,L7,l7);
                        gp1.addRow(2,L8,l8);
                        gp1.setVgap(5);
                        gp1.setHgap(5);
                        vv1.getChildren().addAll(u5,gp,gp1);
                    } else {
                        System.out.println("Username and password not found.");
                    }
                }
            }
        } catch (Exception e1) {
            e1.printStackTrace();
        }
         }
       };
       u3.setOnAction(dis);
        EventHandler<ActionEvent> ad=new EventHandler<ActionEvent>()
       {
         public void handle(ActionEvent e)
         {
             String url = "jdbc:mysql://localhost:3306/db";
            String user = "root";
              String password = "j1a2n3a4";
               if(t1.getText().isEmpty()|| t2.getText().isEmpty())
                {
                StackPane sp=new StackPane();
                Text tt=new Text("ENTER ALL THE DETAILS");
                tt.setStyle("-fx-font-size:15px;");
                tt.setFill(javafx.scene.paint.Color.RED);
                sp.getChildren().addAll(new Rectangle(200,50,Color.WHITE),tt);
                Timeline tl=new Timeline(new KeyFrame(Duration.ZERO, e1->{v3.getChildren().add(sp);}),new KeyFrame(Duration.seconds(1),e1->{v3.getChildren().remove(sp);}));
                tl.play();
                t1.setText("");
                t2.setText("");
                }
               
                else
                {

               try (Connection connection = DriverManager.getConnection(url, user, password)) {
                  // Assuming you have a table named 'users' with columns 'username' and 'password'
                  String query = "SELECT * FROM admin WHERE a_name = ? AND pass = ?";
                try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
                preparedStatement.setString(1, t1.getText());
                preparedStatement.setString(2, t2.getText());

                try (ResultSet resultSet = preparedStatement.executeQuery()) {
                    if (resultSet.next()) {
                         stage.setScene(as);
                         un=t1.getText();
                         p=Integer.parseInt(t2.getText());
                    } else {
                StackPane sp=new StackPane();
                Text tt=new Text("Invalid User ID or Password");
                tt.setStyle("-fx-font-size:15px;");
                tt.setFill(javafx.scene.paint.Color.RED);
                sp.getChildren().addAll(new Rectangle(240,50,Color.WHITE),tt);
                Timeline tl=new Timeline(new KeyFrame(Duration.ZERO, e1->{v3.getChildren().add(sp);}),new KeyFrame(Duration.seconds(1),e1->{v3.getChildren().remove(sp);}));
                tl.play();
                t1.setText("");
                t2.setText("");
                    }
                }
            }
        } catch (Exception e1) {
            e1.printStackTrace();
        }
              
         }
         }
       };
      b31.setOnAction(ad);
      EventHandler<ActionEvent> eaa=new EventHandler<ActionEvent>()
       {
         public void handle(ActionEvent e)
         {
        
    // JDBC variables for opening, closing, and managing connection
        String username = un; // The username to search for
        String name = Tau1.getText();
        int Age=Integer.parseInt(Tau2.getText());
        String hi = Tau3.getText(); 
        String d=Tau4.getText();
        String ti=Tau5.getText();
        if(Tau1.getText().isEmpty()||Tau2.getText().isEmpty()||Tau3.getText().isEmpty()||Tau4.getText().isEmpty()||Tau5.getText().isEmpty())
        {
            StackPane sp=new StackPane();
                Text tt=new Text("ENTER ALL THE DETAILS");
                tt.setStyle("-fx-font-size:15px;");
                tt.setFill(javafx.scene.paint.Color.RED);
                sp.getChildren().addAll(new Rectangle(200,50,Color.WHITE),tt);
                Timeline tl=new Timeline(new KeyFrame(Duration.ZERO, e1->{vv1.getChildren().add(sp);}),new KeyFrame(Duration.seconds(1),e1->{v3.getChildren().remove(sp);}));
                tl.play();
                Tau1.setText("");
                Tau2.setText("");
                Tau3.setText("");
                Tau4.setText("");
                Tau5.setText("");
        }
        else{
            try {
           String url = "jdbc:mysql://localhost:3306/db";
            String user = "root";
              String password = "j1a2n3a4";
 
            // Establish the connection to MySQL database
           Connection connection = DriverManager.getConnection(url, user, password);

            // SQL query to retrieve the row based on username
            String selectQuery = "SELECT * FROM login WHERE user_name = ?";
            PreparedStatement selectStatement = connection.prepareStatement(selectQuery);
            selectStatement.setString(1, username);

            ResultSet resultSet = selectStatement.executeQuery();

            // Check if the row exists
            if (resultSet.next()) {
                // Update the row with new data
                String updateQuery = "UPDATE login SET Name= ?, Age= ?, Health_issue= ?, date= ?, time= ? WHERE user_name= ?";
                PreparedStatement updateStatement = connection.prepareStatement(updateQuery);
                updateStatement.setString(1, name);
                updateStatement.setInt(2, Age);
                updateStatement.setString(3, hi);
                updateStatement.setString(4, d);
                updateStatement.setString(5, ti);
                updateStatement.setString(6, username);
                int rowsUpdated = updateStatement.executeUpdate();
                if (rowsUpdated > 0) {
                    System.out.println("Data updated successfully for username: " + username);
                } else {
                    System.out.println("Failed to update data for username: " + username);
                }
            } else {
                System.out.println("Username not found: " + username);
            }

        } catch (SQLException e1) {
            e1.printStackTrace();
        }

        }
         }
       };
       bbb1.setOnAction(eaa);
        EventHandler<ActionEvent> eAA=new EventHandler<ActionEvent>()
       {
         public void handle(ActionEvent e)
         {
            
 
    // JDBC variables for opening, closing, and managing connection
   
        String username = un; // The username to search for
        String medN= TAu1.getText();
        String add= TAu2.getText(); 
        String med=TAu3.getText();
        if(TAu1.getText().isEmpty()||TAu2.getText().isEmpty()||TAu3.getText().isEmpty())
        {
            StackPane sp=new StackPane();
                Text tt=new Text("ENTER ALL THE DETAILS");
                tt.setStyle("-fx-font-size:15px;");
                tt.setFill(javafx.scene.paint.Color.RED);
                sp.getChildren().addAll(new Rectangle(200,50,Color.WHITE),tt);
                Timeline tl=new Timeline(new KeyFrame(Duration.ZERO, e1->{vv1.getChildren().add(sp);}),new KeyFrame(Duration.seconds(1),e1->{v3.getChildren().remove(sp);}));
                tl.play();
                TAu1.setText("");
                TAu2.setText("");
                TAu3.setText("");
        }
        else{
        try {
           String url = "jdbc:mysql://localhost:3306/db";
            String user = "root";
              String password = "j1a2n3a4";
            // Establish the connection to MySQL database
           Connection connection = DriverManager.getConnection(url, user, password);

            // SQL query to retrieve the row based on username
            String selectQuery = "SELECT * FROM login WHERE user_name = ?";
            PreparedStatement selectStatement = connection.prepareStatement(selectQuery);
            selectStatement.setString(1, username);
            ResultSet resultSet = selectStatement.executeQuery();
            // Check if the row exists
            if (resultSet.next()) {
                // Update the row with new data
                String updateQuery = "UPDATE login SET Med_name= ?, Address= ?, Medicine= ? WHERE user_name= ?";
                PreparedStatement updateStatement = connection.prepareStatement(updateQuery);
                updateStatement.setString(1, medN);
                updateStatement.setString(2, add);
                updateStatement.setString(3, med);
                updateStatement.setString(4, username);
                int rowsUpdated = updateStatement.executeUpdate();
                if (rowsUpdated > 0) {
                    System.out.println("Data updated successfully for username: " + username);
                } else {
                    System.out.println("Failed to update data for username: " + username);
                }
            } else {
                System.out.println("Username not found: " + username);
            }

        } catch (SQLException e1) {
            e1.printStackTrace();
        }  } }
       };
       BBB1.setOnAction(eAA);
       EventHandler<ActionEvent> ad1=new EventHandler<ActionEvent>()
       {
         public void handle(ActionEvent e)
         {
             String url = "jdbc:mysql://localhost/db";
                String username = "root";
                String password = "j1a2n3a4";

               try (Connection connection = DriverManager.getConnection(url, username, password)) {
                  // Assuming you have a table named 'users' with columns 'username' and 'password'
                  String query = "SELECT * FROM login WHERE user_name = ?";
                try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
                preparedStatement.setString(1, at.getText());

                try (ResultSet resultSet = preparedStatement.executeQuery()) {
                    if (resultSet.next()) {
                         av.getChildren().clear();
                        av.getChildren().addAll(bp1,al1,ah,aab1,aab2,aab3);
                    } else {
                StackPane sp=new StackPane();
                Text tt=new Text("Invalid User name");
                tt.setStyle("-fx-font-size:15px;");
                tt.setFill(javafx.scene.paint.Color.RED);
                sp.getChildren().addAll(new Rectangle(200,50,Color.WHITE),tt);
                Timeline tl=new Timeline(new KeyFrame(Duration.ZERO, e1->{av.getChildren().add(sp);}),new KeyFrame(Duration.seconds(1),e1->{av.getChildren().remove(sp);}));
                tl.play();
                    }
                }
            }
        } catch (Exception e1) {
            e1.printStackTrace();
        }
         }
       };
       ab.setOnAction(ad1);
       EventHandler<ActionEvent> ad2=new EventHandler<ActionEvent>()
       {
         public void handle(ActionEvent e)
         {
             stage.setScene(s1);
         }
       };
       asb.setOnAction(ad2);
        EventHandler<ActionEvent> ad4=new EventHandler<ActionEvent>()
       {
         public void handle(ActionEvent e)
         {
            try{
             String url = "jdbc:mysql://localhost:3306/db";
            String user = "root";
              String password = "j1a2n3a4";
           Connection connection = DriverManager.getConnection(url, user, password);
             String username=at.getText();
            // SQL query to retrieve the row based on username
            String selectQuery = "SELECT * FROM login WHERE user_name = ?";
            PreparedStatement selectStatement = connection.prepareStatement(selectQuery);
            selectStatement.setString(1, username);

            ResultSet resultSet = selectStatement.executeQuery();

            // Check if the row exists
            if (resultSet.next()) {
                // Update the row with new data
                String updateQuery = "UPDATE login SET Name= NULL, Age= NULL, Health_issue= NULL, date= NULL, time= NULL WHERE user_name= ?";
                PreparedStatement updateStatement = connection.prepareStatement(updateQuery);
                updateStatement.setString(1, username);
                updateStatement.executeUpdate();
                 StackPane sp=new StackPane();
                Text tt=new Text("Appoinment CLEARED Successfully");
                tt.setStyle("-fx-font-size:15px;");
                tt.setFill(javafx.scene.paint.Color.GREEN);
                sp.getChildren().addAll(new Rectangle(240,50,Color.WHITE),tt);
                Timeline tl=new Timeline(new KeyFrame(Duration.ZERO, e1->{av.getChildren().add(sp);}),new KeyFrame(Duration.seconds(1),e1->{av.getChildren().remove(sp);}));
                tl.play();
            }

        } catch (SQLException e1) {
            e1.printStackTrace();
        }
         }
       };
       aab1.setOnAction(ad4);
        EventHandler<ActionEvent> ad5=new EventHandler<ActionEvent>()
       {
         public void handle(ActionEvent e)
         {
             try{
             String url = "jdbc:mysql://localhost:3306/db";
            String user = "root";
              String password = "j1a2n3a4";
           Connection connection = DriverManager.getConnection(url, user, password);
             String username=at.getText();
            // SQL query to retrieve the row based on username
            String selectQuery = "SELECT * FROM login WHERE user_name = ?";
            PreparedStatement selectStatement = connection.prepareStatement(selectQuery);
            selectStatement.setString(1, username);

            ResultSet resultSet = selectStatement.executeQuery();

            // Check if the row exists
            if (resultSet.next()) {
                // Update the row with new data
                String updateQuery = "UPDATE login SET Med_name= NULL, Address= NULL, Medicine= NULL WHERE user_name= ?";
                PreparedStatement updateStatement = connection.prepareStatement(updateQuery);
                updateStatement.setString(1, username);
                updateStatement.executeUpdate();
                 StackPane sp=new StackPane();
                Text tt=new Text("Order CLEARED Successfully");
                tt.setStyle("-fx-font-size:15px;");
                tt.setFill(javafx.scene.paint.Color.GREEN);
                sp.getChildren().addAll(new Rectangle(240,50,Color.WHITE),tt);
                Timeline tl=new Timeline(new KeyFrame(Duration.ZERO, e1->{av.getChildren().add(sp);}),new KeyFrame(Duration.seconds(1),e1->{av.getChildren().remove(sp);}));
                tl.play();
            }

        } catch (SQLException e1) {
            e1.printStackTrace();
        }
         }
       };
       aab2.setOnAction(ad5);
        EventHandler<ActionEvent> ad6=new EventHandler<ActionEvent>()
       {
         public void handle(ActionEvent e)
         {
            String url = "jdbc:mysql://localhost:3306/db";
        String username = "root";
        String password = "j1a2n3a4";

        // Replace "your_table" with your actual table name
        String tableName = "login";
        String usernameToDelete = at.getText();

        try (Connection connection = DriverManager.getConnection(url, username, password)) {
            // Create a PreparedStatement with the DELETE query
            String deleteQuery = "DELETE FROM " + tableName + " WHERE user_name = ?";
            try (PreparedStatement preparedStatement = connection.prepareStatement(deleteQuery)) {
                // Set the username parameter
                preparedStatement.setString(1, usernameToDelete);

                // Execute the query to delete the row
                int rowsAffected = preparedStatement.executeUpdate();

                if (rowsAffected > 0) {
                    System.out.println("Row deleted successfully!");
                 StackPane sp=new StackPane();
                Text tt=new Text("User DELETED Successfully");
                tt.setStyle("-fx-font-size:15px;");
                tt.setFill(javafx.scene.paint.Color.GREEN);
                sp.getChildren().addAll(new Rectangle(240,50,Color.WHITE),tt);
                Timeline tl=new Timeline(new KeyFrame(Duration.ZERO, e1->{av.getChildren().add(sp);}),new KeyFrame(Duration.seconds(1),e1->{av.getChildren().remove(sp);}));
                tl.play();
                } else {
                    System.out.println("No matching row found for the username: " + usernameToDelete);
                }
            }
        } catch (SQLException e1) {
            e1.printStackTrace();
        }
         }
       };
       aab3.setOnAction(ad6);
    }
   
    public static void main(String[] args) {
        launch();
    }

}
