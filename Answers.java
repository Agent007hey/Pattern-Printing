import java.util.*;

public class Answers {

  // 1 Solid Rectangle
  public static void SolidRec(int num) {
    for (int i = 1; i <= num - 1; i++) {
      for (int j = 1; j <= num; j++) {
        System.out.print("*");
      }
      System.out.println();

    }
  }

  // 2 Hollow Rectangle
  public static void HollowRec(int num) {

    for (int i = 1; i <= num - 1; i++) {
      for (int j = 1; j <= num; j++) {
        if (i == 1 || j == 1 || i == num - 1 || j == num) {
          System.out.print("*");
        } else {
          System.out.print(" ");
        }
      }
      System.out.println();
    }

  }

  // left triangle
  public static void LeftTri(int num) {
    for (int i = 1; i <= num; i++) {
      for (int j = 1; j <= i; j++) {
        System.out.print("*");
      }
      System.out.println();
    }
  }

  // Inverted Left Triangle
  public static void InvertedLeftTri(int num) {
    for (int i = num; i >= 1; i--) {
      for (int j = 1; j <= i; j++) {
        System.out.print("*");
      }
      System.out.println();
    }
  }

  // Right Triangle
  public static void RightTri(int num) {
    for (int i = 1; i <= num; i++) {
      // space
      for (int j = 1; j <= num - i; j++) {
        System.out.print(" ");
      }
      // Star
      for (int j = 1; j <= i; j++) {
        System.out.print("*");
      }
      System.out.println();
    }
  }

  // Inverted Right Triangle
  public static void InvertedRightTri(int num) {
    for (int i = num; i >= 1; i--) {
      // space
      for (int j = 1; j <= num - i; j++) {
        System.out.print(" ");
      }
      for (int j = 1; j <= i; j++) {
        System.out.print("*");
      }
      System.out.println();

    }
  }

  // Full Pyramid
  public static void FullPyramid(int num) {
    for (int i = 1; i <= num; i++) {
      // space
      for (int j = 1; j <= num - i; j++) {
        System.out.print(" ");
      }

      // star
      for (int j = 1; j <= 2 * i - 1; j++) {
        System.out.print("*");
      }

      System.out.println();
    }
  }

  // Inverted Full Pyramid
  public static void InvertedFullPyramid(int num) {
    for (int i = num; i >= 1; i--) {
      // space
      for (int j = 1; j <= num - i; j++) {
        System.out.print(" ");
      }

      // star
      for (int j = 1; j <= 2 * i - 1; j++) {
        System.out.print("*");
      }

      System.out.println();
    }

  }

  // Hollow pyramid
  public static void HollowPyramid(int num) {
    for (int i = 1; i <= num; i++) {
      // space
      for (int j = 1; j <= num - i; j++) {
        System.out.print(" ");
      }

      // star
      for (int j = 1; j <= 2 * i - 1; j++) {
        if (i == num || j == 1 || j == 2 * i - 1) {
          System.out.print("*");
        } else {
          System.out.print(" ");
        }
      }
      System.out.println();
    }
  }

  // Diamond
  public static void Diamond(int num) {

    // Upper half
    for (int i = 1; i <= num; i++) {
      // space
      for (int j = 1; j <= num - i; j++) {
        System.out.print(" ");
      }
      // star
      for (int j = 1; j <= 2 * i - 1; j++) {
        System.out.print("*");
      }
      System.out.println();
    }

    // Lower half
    for (int i = num - 1; i >= 1; i--) {
      // space
      for (int j = 1; j <= num - i; j++) {
        System.out.print(" ");
      }
      // star
      for (int j = 1; j <= 2 * i - 1; j++) {
        System.out.print("*");
      }
      System.out.println();
    }
  }

  // Hollow diamond
  public static void HollowDiamond(int num) {

    // Upper half
    for (int i = 1; i <= num; i++) {
      // space
      for (int j = 1; j <= num - i; j++) {
        System.out.print(" ");
      }
      // star
      for (int j = 1; j <= 2 * i - 1; j++) {
        if (j == 2 * i - 1 || j == 1) {

          System.out.print("*");
        } else {
          System.out.print(" ");
        }
      }
      System.out.println();
    }

    // Lower half
    for (int i = num - 1; i >= 1; i--) {
      // space
      for (int j = 1; j <= num - i; j++) {
        System.out.print(" ");
      }
      // star
      for (int j = 1; j <= 2 * i - 1; j++) {
        if (i == num || j == 2 * i - 1 || j == 1) {

          System.out.print("*");
        } else {
          System.out.print(" ");
        }
      }
      System.out.println();
    }
  }

  // Butterfly
  public static void Butterfly(int num) {
    // Upper Half
    for (int i = 1; i <= num; i++) {

      // Left Wing
      for (int j = 1; j <= i; j++) {

        System.out.print("*");

      }

      // Middle Spaces
      for (int j = 1; j <= 2 * (num - i); j++) {
        System.out.print(" ");
      }

      // Right Wing
      for (int j = 1; j <= i; j++) {

        System.out.print("*");

      }

      System.out.println();
    }

    // Lower Half
    for (int i = num - 1; i >= 1; i--) {

      // Left Wing
      for (int j = 1; j <= i; j++) {

        System.out.print("*");

      }

      // Middle Spaces
      for (int j = 1; j <= 2 * (num - i); j++) {
        System.out.print(" ");
      }

      // Right Wing
      for (int j = 1; j <= i; j++) {

        System.out.print("*");

      }

      System.out.println();
    }
  }

  // Hollow butterfly
  public static void hollowButterfly(int n) {

    // Upper Half
    for (int i = 1; i <= n; i++) {

      // Left Wing
      for (int j = 1; j <= i; j++) {
        if (j == 1 || j == i) {
          System.out.print("*");
        } else {
          System.out.print(" ");
        }
      }

      // Middle Spaces
      for (int j = 1; j <= 2 * (n - i); j++) {
        System.out.print(" ");
      }

      // Right Wing
      for (int j = 1; j <= i; j++) {
        if (j == 1 || j == i) {
          System.out.print("*");
        } else {
          System.out.print(" ");
        }
      }

      System.out.println();
    }

    // Lower Half
    for (int i = n - 1; i >= 1; i--) {

      // Left Wing
      for (int j = 1; j <= i; j++) {
        if (j == 1 || j == i) {
          System.out.print("*");
        } else {
          System.out.print(" ");
        }
      }

      // Middle Spaces
      for (int j = 1; j <= 2 * (n - i); j++) {
        System.out.print(" ");
      }

      // Right Wing
      for (int j = 1; j <= i; j++) {
        if (j == 1 || j == i) {
          System.out.print("*");
        } else {
          System.out.print(" ");
        }
      }

      System.out.println();
    }
  }

  // HourGlass
  public static void HourGlass(int num) {
    // upper part
    for (int i = num; i >= 1; i--) {
      // space
      for (int j = 1; j <= num - i; j++) {
        System.out.print(" ");
      }

      // star
      for (int j = 1; j <= 2 * i - 1; j++) {
        System.out.print("*");
      }

      System.out.println();
    }

    // Lower part
    for (int i = 2; i <= num; i++) {
      // space
      for (int j = 1; j <= num - i; j++) {
        System.out.print(" ");
      }

      // star
      for (int j = 1; j <= 2 * i - 1; j++) {
        System.out.print("*");
      }

      System.out.println();
    }

  }

  // Floyd's Triangle
  public static void Floyd(int num) {
    int count = 1;
    for (int i = 1; i <= num; i++) {
      // space
      for (int j = 1; j <= num - i; j++) {
        System.out.print(" ");
      }
      // number
      for (int j = 1; j <= i; j++) {
        System.out.print(count + " ");
        count++;
      }
      System.out.println();
    }
  }

  // Simple Number Triangle
  public static void SimpleNumTri(int num) {
    for (int i = 1; i <= num; i++) {
      for (int j = 1; j <= num - i; j++) {
        System.out.print(" ");
      }

      // number
      for (int j = 1; j <= i; j++) {
        System.out.print(j + " ");
      }
      System.out.println();
    }
  }

  // reverse number triangle
  public static void RevNumTri(int num) {
    for (int i = num; i >= 1; i--) {
      for (int j = 1; j <= num - i; j++) {
        System.out.print(" ");
      }
      // number
      for (int j = 1; j <= i; j++) {
        System.out.print(j + " ");
      }
      System.out.println();
    }
  }

  // Repeated number Triangle
  public static void RepeatNumTri(int num) {
    for (int i = 1; i <= num; i++) {
      // space
      for (int j = 1; j <= num - i; j++) {
        System.out.print(" ");
      }
      // number
      for (int j = 1; j <= i; j++) {
        System.out.print(i + " ");
      }
      System.out.println();
    }
  }

  // Palindrome Triangle
  public static void PalindromeTri(int num) {
    for (int i = 1; i <= num; i++) {
      // space
      for (int j = 1; j <= num - i; j++) {
        System.out.print(" ");
      }
      // number
      for (int j = 1; j <= i; j++) {
        System.out.print(j);
      }
      // number
      for (int j = i - 1; j >= 1; j--) {
        System.out.print(j);
      }
      System.out.println();

    }
  }

  // Binary Triangle
  public static void BinaryTri(int num) {
    boolean check = true;
    for (int i = 1; i <= num; i++) {
      // space
      for (int j = 1; j <= num - i; j++) {
        System.out.print(" ");
      }
      // number
      for (int j = 1; j <= i; j++) {
        if (check) {
          System.out.print(1 + " ");
          check = false;
        } else {
          System.out.print(0 + " ");
          check = true;
        }

      }
      System.out.println();
    }
  }

  // Character Triangle
  public static void CharacterTri(int num) {
    for (int i = 1; i <= num; i++) {
      // space
      for (int j = 1; j <= num - i; j++) {
        System.out.print(" ");
      }
      // character
      char ch = 'A';
      for (int j = 1; j <= i; j++) {
        System.out.print(ch + " ");
        ch++;
      }
      System.out.println();
    }
  }

  // Character Pyramid
  public static void CharacterPyramid(int num) {
    for (int i = 1; i <= num; i++) {
      // space
      for (int j = 1; j <= num - i; j++) {
        System.out.print(" ");
      }
      // Character
      char ch = 'A';
      for (int j = 1; j <= i; j++) {
        System.out.print(ch);
        ch++;
      }

      // character
      ch -= 2;
      ;
      for (int j = 1; j <= i - 1; j++) {
        System.out.print(ch);
        ch--;

      }
      System.out.println();
    }
  }

  // Rhombus
  public static void Rhombus(int num) {
    for (int i = 1; i <= num; i++) {
      // space
      for (int j = 1; j <= num - i; j++) {
        System.out.print(" ");
      }
      // star
      for (int j = 1; j <= num; j++) {
        System.out.print('*');
      }
      System.out.println();
    }
  }

  // Hollow Rhombus
  public static void HollowRhombus(int num) {
    for (int i = 1; i <= num; i++) {
      // space
      for (int j = 1; j <= num - i; j++) {
        System.out.print(" ");
      }
      // star
      for (int j = 1; j <= num; j++) {
        if (j == 1 || i == 1 || i == num || j == num) {

          System.out.print('*');
        } else {
          System.out.print(" ");
        }
      }
      System.out.println();
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Please enter the size ");
    int num = sc.nextInt();
    System.out.println("Pattern for n = " + num);
    // SolidRec(num);
    // HollowRec(num);
    // LeftTri(num);
    // InvertedLeftTri(num);
    // RightTri(num);
    // InvertedRightTri(num);
    // FullPyramid(num);
    // InvertedFullPyramid(num);
    // HollowPyramid(num);
    // Diamond(num);
    // HollowDiamond(num);
    // Butterfly(num);
    // hollowButterfly(num);
    // HourGlass(num);
    // Floyd(num);
    // SimpleNumTri(num);
    // RevNumTri(num);
    // RepeatNumTri(num);
    // PalindromeTri(num);
    // BinaryTri(num);
    // CharacterTri(num);
    // CharacterPyramid(num);
    // Rhombus(num);
    // HollowRhombus(num);

  }
}