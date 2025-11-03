import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class ArithmeticGame extends JFrame {
	private final JTextField leftField;
	private final JTextField rightField;
	private final JTextField resultField;

	public ArithmeticGame() {
		super("Arithmetic Game");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setResizable(false);

		JPanel content = new JPanel();
		content.setBorder(new EmptyBorder(16, 16, 16, 16));
		content.setBackground(new Color(0xF7F7F7));
		content.setLayout(new GridBagLayout());

		GridBagConstraints c = new GridBagConstraints();
		c.insets = new Insets(8, 8, 8, 8);
		c.gridy = 0;

		leftField = createSquareField();
		c.gridx = 0;
		content.add(leftField, c);

		JLabel plus = createOperatorLabel("+");
		c.gridx = 1;
		content.add(plus, c);

		rightField = createSquareField();
		c.gridx = 2;
		content.add(rightField, c);

		JLabel equals = createOperatorLabel("=");
		c.gridx = 3;
		content.add(equals, c);

		resultField = createSquareField();
		c.gridx = 4;
		content.add(resultField, c);

		JButton submit = new JButton("Submit");
		submit.addActionListener(this::onSubmit);
		c.gridy = 1;
		c.gridx = 4;
		c.anchor = GridBagConstraints.LINE_END;
		content.add(submit, c);

		setContentPane(content);
		pack();
		setLocationRelativeTo(null);
	}

	private JTextField createSquareField() {
		JTextField field = new JTextField();
		field.setHorizontalAlignment(SwingConstants.CENTER);
		field.setPreferredSize(new Dimension(80, 80));
		field.setFont(field.getFont().deriveFont(Font.BOLD, 24f));
		field.setBorder(BorderFactory.createLineBorder(new Color(0x8A8A8A), 2));
		field.setBackground(Color.WHITE);
		return field;
	}

	private JLabel createOperatorLabel(String op) {
		JLabel label = new JLabel(op, SwingConstants.CENTER);
		label.setPreferredSize(new Dimension(40, 80));
		label.setFont(label.getFont().deriveFont(Font.BOLD, 28f));
		return label;
	}

	private void onSubmit(ActionEvent e) {
		// Touch the event source to avoid unused-parameter warnings in strict linters
		if (e.getSource() == null) {
			return;
		}
		try {
			String leftText = leftField.getText().trim();
			String rightText = rightField.getText().trim();
			if (!leftText.isEmpty() && !rightText.isEmpty()) {
				int a = Integer.parseInt(leftText);
				int b = Integer.parseInt(rightText);
				resultField.setText(String.valueOf(a + b));
			}
		} catch (NumberFormatException ex) {
			// Ignore invalid input; keep UI simple for this outline
		}
	}

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> new ArithmeticGame().setVisible(true));
	}
}


