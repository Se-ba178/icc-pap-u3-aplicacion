import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;

public class Ventana extends JFrame {

    private final Pista pista;
    private final JPanel lienzo;
    private final JLabel estado;

    private static final int IZQ = 65;
    private static final int ALTO = 55;

    private Point mouse;

    private boolean mostrarD = false;

    public Ventana(Pista pista) {
        super("Carrera de Hilos");

        this.pista = pista;
        estado = new JLabel();

        lienzo = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                dibujar(g, pista.vista());
            }
        };

        lienzo.setBackground(Color.WHITE);
        lienzo.setPreferredSize(
            new Dimension(IZQ + pista.meta() + 65, 300)
        );

        lienzo.addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
                mouse = e.getPoint();
            }

            @Override
            public void mouseDragged(MouseEvent e) {
                mouse = e.getPoint();
            }
        });

        lienzo.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseExited(MouseEvent e) {
                mouse = null;
                pista.acelerar(null);
            }
        });

        add(new JScrollPane(lienzo), BorderLayout.CENTER);

        JPanel controles = new JPanel();

        for (String nombre : new String[]{"A", "B"}) {
            JButton btnClonar = new JButton("Clonar " + nombre);

            btnClonar.addActionListener(e -> {
                pista.clonar(nombre);
            });

            controles.add(btnClonar);
        }

        controles.add(estado);
        add(controles, BorderLayout.SOUTH);

        Timer refresco = new Timer(30, null);

        refresco.addActionListener(e -> {
            Pista.Vista vista = pista.vista();

            actualizarMouse(vista);

            int alto = Math.max(
                300,
                45 + vista.corredores().size() * ALTO
            );

            if (lienzo.getPreferredSize().height != alto) {
                lienzo.setPreferredSize(
                    new Dimension(IZQ + pista.meta() + 65, alto)
                );

                lienzo.revalidate();
            }

            lienzo.repaint();

            if (vista.ganador() != null) {
                estado.setText("Ganador: " + vista.ganador());
                refresco.stop();
            }
        });

        refresco.start();

        JButton btnReiniciar = new JButton("Reiniciar");

        btnReiniciar.addActionListener(e -> {
            mouse = null;
            pista.acelerar(null);
            pista.reiniciar();

            estado.setText("En carrera");
            refresco.restart();
            lienzo.repaint();
        });

        controles.add(btnReiniciar);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);

        //Boton agregado para mostrar distancia entre ambos 
        JButton btnDis = new JButton("Mostrar Distancia");
        btnDis.addActionListener(e ->{
            mostrarD = !mostrarD;
            btnDis.setText(mostrarD ? "Ocultar Distancia " : "Mostrar Distancia ");
            lienzo.repaint();
        });

        controles.add(btnDis);

        //Boton para salir 
        JButton btnSalir = new JButton("Salir");
        btnSalir.addActionListener(e -> {
            dispose();
        }
        );
        controles.add(btnSalir);

    }

    private void dibujar(Graphics g, Pista.Vista vista) {
        int metaX = IZQ + pista.meta();
        Graphics2D g2 = (Graphics2D) g;
        g2.setStroke(new BasicStroke(3));

        g.setColor(Color.BLACK);
        g.drawString("META", metaX - 15, 18);

        g.setColor(Color.LIGHT_GRAY);
        g.drawLine(metaX, 25, metaX, lienzo.getHeight());

        int y = 35;

        //Contadores de corredores 
        g.setColor(Color.ORANGE);
        g.drawString("Corredores: " + vista.corredores().size(), IZQ +250, 20);

        for (Pista.Estado c : vista.corredores()) {
            g.setColor(Color.DARK_GRAY);
            g.drawString(c.nombre(), 8, y + 19);
            g.drawLine(IZQ, y + 35, metaX, y + 35);

            int x = IZQ +c.x();
            int ancho = 65;
            int alto =28;

            // Rectangulo bus
            g.setColor(c.color());
            g.fillRoundRect(x, y, ancho, alto, 10, 10);

            //Llantas
            g.setColor(Color.BLACK);
            g.fillOval(x +8, y + alto -6 , 14, 14);
            g.fillOval(x + ancho -22, y + alto -6 , 14, 14);

            if(mostrarD ){
                g.setColor(Color.BLACK);
                g.drawString("Distancia: " + c.x() + " px", IZQ, y-5);

            }

            y += ALTO;
        }
    }

    private void actualizarMouse(Pista.Vista vista) {
        String seleccionado = null;
        int y = 35;

        for (Pista.Estado c : vista.corredores()) {
            Rectangle carro = new Rectangle(
                IZQ + c.x(),
                y,
                65, 28
            );

            if (mouse != null && carro.contains(mouse)) {
                seleccionado = c.nombre();
                break;
            }

            y += ALTO;
        }

        pista.acelerar(seleccionado);
    }
}