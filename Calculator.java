import java.applet.Applet;
import java.awt.*;
import java.awt.event.*;
import java.lang.Math;

/*
<applet code="Calculator1.class" width="500" height="600">
</applet>
*/

public class Calculator1 extends Applet implements ActionListener
{
Label  a;
TextField  t;
double a4,w4,c4;
char op;
Button w, x,z,y;
Button b0, b1, b2, b3, b4, b5, b6, b7, b8, b9;
Button bMul, bSub, bDiv, bAdd, bEq, bDot,bSqrt, bSquare;
Button bInverse, bPlusMinus,bSin,bCos,bTan,basin,bLog;




public void init()
{
setLayout(null);



a = new Label("Standard");
t = new TextField();
t.setEditable(false);
 
w=new Button("ABS");
x=new Button("Backspace");
y=new Button("Clear");
z=new Button("%");

bInverse = new Button("1/x"); 
bSquare = new Button("x2");
bSqrt = new Button("Sqrt");
bDiv = new Button("/");
        
b7 = new Button("7");
b8 = new Button("8");
b9 = new Button("9"); 
bMul = new Button("*");

b4 = new Button("4");
b5 = new Button("5"); 
b6 = new Button("6");
bSub = new Button("-");

b1 = new Button("1");
b2 = new Button("2");
b3 = new Button("3");
bAdd = new Button("+");

bPlusMinus = new Button("+/-");
b0 = new Button("0");
bDot = new Button(".");
bEq = new Button("=");

bSin = new Button("sin");
bCos = new Button("cos");
bTan = new Button("tan");
basin = new Button("asin");
bLog=new Button("log");
              

add(a);
add(t);
add(w);
add(x);
add(y);
add(z);

add(bInverse);
add(bSquare);
add(bSqrt); 
add(bDiv);

add(b7);
add(b8);
add(b9); 
add(bMul);

add(b4);
add(b5);
add(b6); 
add(bSub);

add(b1);
add(b2);
add(b3); 
add(bAdd);

add(bPlusMinus);
add(b0);
add(bDot); 
add(bEq );

add(bSin);
add(bCos);
add(bTan); 
add(basin );
add(bLog );


t.setBounds(20, 55, 450, 70);
a.setBounds(30, 15, 200, 30);

w.setBounds(20, 140, 85, 55);
x.setBounds(110, 140, 85, 55);
 y.setBounds(200, 140, 85, 55);
z.setBounds(290, 140, 85, 55);
bLog.setBounds(380, 140, 90, 55); 

       
b7.setBounds(20, 210, 85, 55);
b8.setBounds(110, 210, 85, 55);
b9.setBounds(200, 210, 85, 55);
bMul.setBounds(290, 210, 85, 55);
bSqrt.setBounds(380, 210, 90, 55);

       
b4.setBounds(20, 280, 85, 55);
b5.setBounds(110, 280, 85, 55);
b6.setBounds(200, 280, 85, 55);
bSub.setBounds(290, 280, 85, 55);
bSquare.setBounds(380, 280, 90, 55);

        
b1.setBounds(20, 350, 85, 55);
b2.setBounds(110, 350, 85, 55);
b3.setBounds(200, 350, 85, 55);
bAdd.setBounds(290, 350, 85, 55);
bInverse.setBounds(380, 350, 90, 55);

bPlusMinus.setBounds(20, 420, 85, 55);
b0.setBounds(110, 420, 85, 55);
bDot.setBounds(200, 420, 85, 55);
bEq.setBounds(290, 420, 85, 55);
bDiv.setBounds(380, 420, 90, 55);

bSin.setBounds(20, 490, 85, 55);
bCos.setBounds(110, 490, 85, 55);
bTan.setBounds(200, 490, 85, 55);
basin.setBounds(290, 490, 180, 55);

w.addActionListener(this);
x.addActionListener(this);
y.addActionListener(this);
z.addActionListener(this);

b0.addActionListener(this);
b1.addActionListener(this);
b2.addActionListener(this);
b3.addActionListener(this);

b4.addActionListener(this);
b5.addActionListener(this);
b6.addActionListener(this);
b7.addActionListener(this);
b8.addActionListener(this);
b9.addActionListener(this);

bMul.addActionListener(this);
bSub.addActionListener(this);
bAdd.addActionListener(this);
bSqrt.addActionListener(this);
bDiv.addActionListener(this);

bSquare.addActionListener(this);
bDot.addActionListener(this);
bInverse.addActionListener(this);
bEq.addActionListener(this);
bPlusMinus.addActionListener(this);

bSin.addActionListener(this);
bCos.addActionListener(this);
bTan.addActionListener(this);
basin.addActionListener(this);
bLog.addActionListener(this);

}
public void actionPerformed(ActionEvent e1)
{
String s1=e1.getActionCommand();

if(s1.equals("1"))
{
String s4=t.getText().concat("1");
t.setText(s4);
}
if(s1.equals("2"))
{
String s4=t.getText().concat("2");
t.setText(s4);
}
if(s1.equals("3"))
{
String s4=t.getText().concat("3");
t.setText(s4);
}
if(s1.equals("4"))
{
String s4=t.getText().concat("4");
t.setText(s4);
}
if(s1.equals("5"))
{
String s4=t.getText().concat("5");
t.setText(s4);
}
if(s1.equals("6"))
{
String s4=t.getText().concat("6");
t.setText(s4);
}
if(s1.equals("7"))
{
String s4=t.getText().concat("7");
t.setText(s4);
}
if(s1.equals("8"))
{
String s4=t.getText().concat("8");
t.setText(s4);
}
if(s1.equals("9"))
{
String s4=t.getText().concat("9");
t.setText(s4);
}
if(s1.equals("0"))
{
String s4=t.getText().concat("0");
t.setText(s4);
}
if(s1.equals("."))
{
String s4=t.getText().concat(".");
t.setText(s4);
}
if(s1.equals("Clear"))
{
t.setText("");
}

if(s1.equals("Sqrt"))
{
a4=Double.parseDouble(t.getText());
w4=Math.sqrt(a4);
t.setText(""+w4);
}

if(s1.equals("1/x"))
{
a4=Double.parseDouble(t.getText());
w4=1.0/a4;
t.setText(""+w4);
}

if(s1.equals("x2"))
{
a4=Double.parseDouble(t.getText());
w4=a4*a4;
t.setText(""+w4);
}

if(s1.equals("+/-"))
{
a4=Double.parseDouble(t.getText());
w4=-1.0*a4;
t.setText(""+w4);
}

if(s1.equals("ABS"))
{
a4=Double.parseDouble(t.getText());
w4=Math.abs(a4);
t.setText(""+w4);
}

if(s1.equals("sin"))
{
a4=Double.parseDouble(t.getText());
w4=Math.sin((a4*Math.PI)/180.0);
t.setText(""+w4);
}

if(s1.equals("cos"))
{
a4=Double.parseDouble(t.getText());
w4=Math.cos((a4*Math.PI)/180.0);
t.setText(""+w4);
}

if(s1.equals("tan"))
{
a4=Double.parseDouble(t.getText());
w4=Math.tan((a4*Math.PI)/180.0);
t.setText(""+w4);
}

if(s1.equals("asin"))
{
a4=Double.parseDouble(t.getText());
w4=Math.asin((a4*Math.PI)/180.0);
t.setText(""+w4);
}

if(s1.equals("log"))
{
a4=Double.parseDouble(t.getText());
w4=Math.log(a4);
t.setText(""+w4);
}

if(s1.equals("Backspace"))
{
int a4=Integer.parseInt(t.getText());
int w4=a4/10;//10 div
t.setText(""+w4);
}


if(s1.equals("+"))
{
a4=Double.parseDouble(t.getText());
t.setText("");
op='+';
}

if(s1.equals("-"))
{
a4=Double.parseDouble(t.getText());
t.setText("");
op='-';
}

if(s1.equals("*"))
{
a4=Double.parseDouble(t.getText());
t.setText("");
op='*';
}

if(s1.equals("/"))
{
a4=Double.parseDouble(t.getText());
t.setText("");
op='/';
}

if(s1.equals("%"))
{
a4=Double.parseDouble(t.getText());
t.setText("");
op='%';
}

if(s1.equals("="))
{
w4=Double.parseDouble(t.getText());

switch(op)
{
case '+':
c4=a4+w4;
t.setText(""+c4);
break;
case '-':
c4=a4-w4;
t.setText(""+c4);
break;
case '*':
c4=a4*w4;
t.setText(""+c4);
break;
case '/':
c4=a4/w4;
t.setText(""+c4);
break;
case '%':
c4=a4%w4;
t.setText(""+c4);
break;
}
}


}
}
