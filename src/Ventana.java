import javax.swing.*;
import java.awt.*;


public class Ventana extends JFrame{
    private final Pista pista;
    private final JPanel lienzo;

    private final JLabel estado;
    private static final int IZQ=65;
    private static final int ALTO=55;


    public Ventana(Pista pista){
        super("Carrera de Hilos");
        this.pista=pista;
        estado= new JLabel();
        lienzo= new JPanel(){
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                dibujar(g,pista.vista());
            }

            
        };

        lienzo.setBackground(Color.WHITE);
        lienzo.setPreferredSize(new Dimension(IZQ + pista.meta()+ 65, 300));
        add(new JScrollPane(lienzo), BorderLayout.CENTER);

        JPanel controles= new JPanel();

        for(String name : new String[]{"A", "B"}){
            JButton btnClonar = new JButton("Clonar " + name );
            btnClonar.addActionListener(e -> {
                pista.clonar(name);
        });

        controles.add(btnClonar);
        }
        controles.add(estado);
        

        add(controles,BorderLayout.SOUTH);

        Timer refresco=new Timer(30,null);

        refresco.addActionListener(e ->{
            Pista.Vista vista=pista.vista();

            int alto = Math.max(300, 45 + vista.corredores().size() * ALTO);

            if(lienzo.getPreferredSize().height != alto){
                lienzo.setPreferredSize(
                    new Dimension (IZQ + pista.meta() + 65 ,alto));
                lienzo.revalidate();

            }

            lienzo.repaint();

            if(vista.ganador() !=null){
                estado.setText("Ganador : " + vista.ganador());
                refresco.stop();
            }


        });
        refresco.start();

        JButton btnReinicar = new JButton("Reiniciar");
        btnReinicar.addActionListener(e ->{
            pista.reiniciar();
            estado.setText("En carrera ");
            refresco.restart();
            lienzo.repaint();
        });

        controles.add(btnReinicar);




        setDefaultCloseOperation(EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
        

    }
    private void dibujar(Graphics g, Pista.Vista vista) {
                int metaX= IZQ + pista.meta();

                g.setColor(Color.BLACK);
                g.drawString("META", metaX-15, 18);
                g.setColor(Color.LIGHT_GRAY);
                g.drawLine(metaX, 25, metaX, lienzo.getHeight());

                int y= 35;
                for (Pista.Estado c : vista.corredores()) {
                    g.setColor(Color.DARK_GRAY);
                    g.drawString(c.nombre(), 8, y + 19);

                    g.setColor(Color.DARK_GRAY);
                    g.drawLine(IZQ, y+35,metaX,y+35);

                    g.setColor(c.color());
                    g.fillRect(IZQ + c.x(), y, Pista.LADO, Pista.LADO);

                    y += ALTO;
                    
                }
    }
    
}
