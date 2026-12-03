public class Main
{
    public static void main(String[] args)
    {
        Turtle snoppy = new Turtle();
        snoppy.shapeSize(15, 50);
        snoppy.speed(1);

        // พื้นหิมะ
        snoppy.up();
        snoppy.setPosition(-400, -180);
        snoppy.down();
        snoppy.penColor("aliceblue");
        snoppy.width(120);
        snoppy.setDirection(0);
        snoppy.forward(800);

        // ลำตัว
        int[] ballY = {-100, -5, 65};
        int[] ballSize = {65, 48, 33};

        for (int i = 0; i < 3; i++) {
            int y = ballY[i];
            int r = ballSize[i];
            snoppy.penColor("aliceblue");
            snoppy.width(4);

            while (r > 0) {
                double step = (2.0 * Math.PI * r) / 36;
                snoppy.up();
                snoppy.setPosition(0, y - r);
                snoppy.setDirection(0);
                snoppy.down();

                for (int s = 0; s < 36; s++) {
                    snoppy.forward(step);
                    snoppy.left(10);
                }
                r -= 3;
            }
        }

        // กระดุม
        snoppy.penColor("black");
        snoppy.width(3);
        for (int b = 0; b < 3; b++) {
            int y = 15 - (b * 20);
            for (int r = 5; r > 0; r -= 2) {
                double step = (2.0 * Math.PI * r) / 24;
                snoppy.up();
                snoppy.setPosition(0, y - r);
                snoppy.setDirection(0);
                snoppy.down();

                for (int s = 0; s < 24; s++) {
                    snoppy.forward(step);
                    snoppy.left(15);
                }
            }
        }

        // ตา
        for (int side = 0; side < 2; side++) {
            int x = -12;
            if (side == 1) {
                x = 12;
            }
            for (int r = 4; r > 0; r -= 2) {
                double step = (2.0 * Math.PI * r) / 24;
                snoppy.up();
                snoppy.setPosition(x, 75 - r);
                snoppy.setDirection(0);
                snoppy.down();

                for (int s = 0; s < 24; s++) {
                    snoppy.forward(step);
                    snoppy.left(15);
                }
            }
        }

        // จมูก
        snoppy.up();
        snoppy.setPosition(0, 63);
        snoppy.down();
        snoppy.penColor("orange");
        snoppy.width(6);
        snoppy.setDirection(0);
        snoppy.forward(22);

        // ผ้าพันคอ
        snoppy.penColor("red");
        snoppy.width(12);
        snoppy.up();
        snoppy.setPosition(-28, 36);
        snoppy.down();
        snoppy.setDirection(0);
        snoppy.forward(56);

        // หางผ้าพันคอ
        for (int t = 0; t < 4; t++) {
            snoppy.up();
            snoppy.setPosition(16, 30 - (t * 10));
            snoppy.down();
            snoppy.setDirection(270);
            snoppy.forward(10);
        }

        // หมวก
        snoppy.penColor("black");
        snoppy.width(8);
        snoppy.up();
        snoppy.setPosition(-38, 95);
        snoppy.down();
        snoppy.setDirection(0);
        snoppy.forward(76);

        snoppy.width(36);
        snoppy.up();
        snoppy.setPosition(-18, 114);
        snoppy.down();
        snoppy.forward(36);

        snoppy.penColor("red");
        snoppy.width(6);
        snoppy.up();
        snoppy.setPosition(-22, 102);
        snoppy.down();
        snoppy.forward(44);

        // แขนกิ่งไม้
        snoppy.penColor("brown");
        for (int side = 0; side < 2; side++) {
            int startX = -42;
            int dir = 150;
            if (side == 1) {
                startX = 42;
                dir = 30;
            }

            snoppy.width(5);
            snoppy.up();
            snoppy.setPosition(startX, 5);
            snoppy.down();
            snoppy.setDirection(dir);
            snoppy.forward(55);

            // กิ่งแยกเล็ก ๆ
            snoppy.width(3);
            snoppy.left(30);
            snoppy.forward(15);
            snoppy.backward(15);
            snoppy.right(60);
            snoppy.forward(15);
        }

        // เกล็ดหิมะ
        int[] fx = {-220, -160, -110, 120, 180, 230, -190, 150};
        int[] fy = {140, 60, 170, 150, 80, 160, -30, -20};

        snoppy.penColor("yellow");
        snoppy.width(2);
        for (int k = 0; k < fx.length; k++) {
            for (int arm = 0; arm < 6; arm++) {
                snoppy.up();
                snoppy.setPosition(fx[k], fy[k]);
                snoppy.down();
                snoppy.setDirection(arm * 60);
                snoppy.forward(12);
            }
        }

        snoppy.up();
    }
}
