
package View;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import java.util.HashMap;

public class Login extends javax.swing.JPanel {

    public Frame frame;
    private HashMap<String, Integer> failedAttemptsMap = new HashMap<>();
    private HashMap<String, Long> lockoutEndTimeMap = new HashMap<>();
    private static int failedAttempts = 0;
    private static final int MAX_ATTEMPTS = 5;
    private static final long LOCKOUT_DURATION = 30000;
    private long currentTime;
    
    public Login() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        usernameFld = new javax.swing.JTextField();
        passwordFld = new javax.swing.JPasswordField();
        registerBtn = new javax.swing.JButton();
        loginBtn = new javax.swing.JButton();

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 48)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("SECURITY Svcs");
        jLabel1.setToolTipText("");

        usernameFld.setBackground(new java.awt.Color(240, 240, 240));
        usernameFld.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        usernameFld.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        usernameFld.setBorder(javax.swing.BorderFactory.createTitledBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 2, true), "USERNAME", javax.swing.border.TitledBorder.CENTER, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 12))); // NOI18N
        usernameFld.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                usernameFldActionPerformed(evt);
            }
        });

        passwordFld.setBackground(new java.awt.Color(240, 240, 240));
        passwordFld.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        passwordFld.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        passwordFld.setBorder(javax.swing.BorderFactory.createTitledBorder(new javax.swing.border.LineBorder(new java.awt.Color(0, 0, 0), 2, true), "PASSWORD", javax.swing.border.TitledBorder.CENTER, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 12))); // NOI18N
        passwordFld.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                passwordFldActionPerformed(evt);
            }
        });

        registerBtn.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        registerBtn.setText("REGISTER");
        registerBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                registerBtnActionPerformed(evt);
            }
        });

        loginBtn.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        loginBtn.setText("LOGIN");
        loginBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                loginBtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(200, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(registerBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(loginBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 178, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(usernameFld)
                    .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(passwordFld, javax.swing.GroupLayout.Alignment.LEADING))
                .addContainerGap(200, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(88, Short.MAX_VALUE)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(50, 50, 50)
                .addComponent(usernameFld, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(passwordFld, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(registerBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(loginBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(126, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents
    private String getUserType(String username) {
        String sql = "SELECT role FROM users WHERE username = ?";
        String driverURL = "jdbc:sqlite:" + "database.db";
    
        try (Connection conn = DriverManager.getConnection(driverURL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
    
            pstmt.setString(1, username);
            ResultSet rs = pstmt.executeQuery();
    
            if (rs.next()) {
                int role = rs.getInt("role");
                switch (role) {
                    case 1: return "Disabled";
                    case 2: return "Client";
                    case 3: return "Staff";
                    case 4: return "Manager";
                    case 5: return "Admin";
                    default: return "Unregistered";
                }
            }
        } catch (Exception ex) {
            System.out.print(ex);
        }
        return "Unregistered";
    }
    private void loginBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_loginBtnActionPerformed
        currentTime = System.currentTimeMillis();    
    
        String username = usernameFld.getText();
        String password = new String(passwordFld.getPassword());
    
        if (lockoutEndTimeMap.containsKey(username) && currentTime < lockoutEndTimeMap.get(username)) {
            JOptionPane.showMessageDialog(this, "Account has been disabled for too many log in attempts.", "Account Locked", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!isUsernameRegistered(username)) {
            JOptionPane.showMessageDialog(this, "Not registered username, try again.", "Invalid Username", JOptionPane.ERROR_MESSAGE);
            incrementFailedAttempts(username); // Update to use per-user tracking
            return;
        }
        if (isUserLocked(username)) {
            JOptionPane.showMessageDialog(this, "Your account is locked. Please contact the Admin.", "Account Locked", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!isPasswordCorrect(username, password)) {
            JOptionPane.showMessageDialog(this, "Wrong Password", "Invalid Password", JOptionPane.ERROR_MESSAGE);
            incrementFailedAttempts(username); // Update to use per-user tracking
            return;
        }
    
        String userType = getUserType(username);
        if (userType.equals("Disabled")) {
            JOptionPane.showMessageDialog(this, "Your account is disabled. Please contact the Admin.", "Account Disabled", JOptionPane.ERROR_MESSAGE);
            return;
        }
    
        JOptionPane.showMessageDialog(this, "Log in Successful as " + userType, "Notice", JOptionPane.INFORMATION_MESSAGE);
        resetFailedAttempts(username); // Reset failed attempts for the user

        // Pass the username to the Frame's init method
        frame.init(frame.main, username);
        // Navigate based on user type
        switch (userType) {
            case "Client":
                frame.clientNav();
                break;
            case "Staff":
                frame.staffNav();
                break;
            case "Manager":
                frame.managerNav();
                break;
            case "Admin":
                frame.adminNav();
                break;
            default:
                JOptionPane.showMessageDialog(this, "Unknown user type.", "Error", JOptionPane.ERROR_MESSAGE);
                break;
        }
    }//GEN-LAST:event_loginBtnActionPerformed

    private void incrementFailedAttempts(String username) {
        int attempts = failedAttemptsMap.getOrDefault(username, 0) + 1;
        failedAttemptsMap.put(username, attempts);

        if (attempts >= MAX_ATTEMPTS) {
            lockoutEndTimeMap.put(username, System.currentTimeMillis() + LOCKOUT_DURATION);

            // Disable the account after 5 failed attempts
            if (attempts >= 5) {
                disableAccount(username);
                JOptionPane.showMessageDialog(this, "Your account has been disabled due to too many failed login attempts.", "Account Disabled", JOptionPane.ERROR_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Too many failed attempts. Account locked for 30 seconds.", "Account Locked", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void resetFailedAttempts(String username) {
        failedAttemptsMap.remove(username);
        lockoutEndTimeMap.remove(username);
    }

    private void registerBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_registerBtnActionPerformed
        usernameFld.setText("");  
        passwordFld.setText("");  
        frame.registerNav();
    }//GEN-LAST:event_registerBtnActionPerformed

    private void usernameFldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_usernameFldActionPerformed
        // TODO add your handling code here: 
        usernameFld.setText(usernameFld.getText().trim());     
  
    }//GEN-LAST:event_usernameFldActionPerformed

    private void passwordFldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_passwordFldActionPerformed
        // TODO add your handling code here:
        passwordFld.setText(new String(passwordFld.getPassword()).trim());

    }//GEN-LAST:event_passwordFldActionPerformed


    private void disableAccount(String username) {
        String sql = "UPDATE users SET role = 1 WHERE username = ?";
        String driverURL = "jdbc:sqlite:" + "database.db";
    
        try (Connection conn = DriverManager.getConnection(driverURL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
    
            pstmt.setString(1, username);
            pstmt.executeUpdate();
        } catch (Exception ex) {
            System.out.print(ex);
        }
    }
    
    //1. Must be an existing user
    public boolean isUsernameRegistered(String username) {
        String sql = "SELECT COUNT(*) FROM users WHERE username = ?";
        String driverURL = "jdbc:sqlite:" + "database.db";
        try (Connection conn = DriverManager.getConnection(driverURL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, username);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next() && rs.getInt(1) > 0) {
                return true; 
            }
        } catch (Exception ex) {
            System.out.print(ex);
        }
        return false;
    }
    
    //4. Password must match
    public boolean isPasswordCorrect(String username, String password) {
        String sql = "SELECT password FROM users WHERE username = ?";
        String driverURL = "jdbc:sqlite:" + "database.db";

        try (Connection conn = DriverManager.getConnection(driverURL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, username);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                String storedPassword = rs.getString("password");
                return storedPassword.equals(password);
            }
        } catch (Exception ex) {
            System.out.print(ex);
        }
        return false;
    }
    private boolean isUserLocked(String username) {
        String sql = "SELECT locked FROM users WHERE username = ?";
        String driverURL = "jdbc:sqlite:" + "database.db";

        try (Connection conn = DriverManager.getConnection(driverURL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, username);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return rs.getInt("locked") == 1;
            }
        } catch (Exception ex) {
            System.out.print(ex);
        }
        return false;
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JButton loginBtn;
    private javax.swing.JPasswordField passwordFld;
    private javax.swing.JButton registerBtn;
    private javax.swing.JTextField usernameFld;
    // End of variables declaration//GEN-END:variables
}
