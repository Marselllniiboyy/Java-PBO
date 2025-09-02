class Mahasiswa {
  String name;
  int umur;

  void perkenalan() {
    System.out.println("Halo saya " + name + " Umur saya " + umur + "tahun");
  }
}

class Dosen {
  String name;
  String matkul;

  void mengajar() {
    System.out.println("Saya " + name + " saya mengajar matakuliah " + matkul);
  }
}

public class Main {
  public static void main(String[] args) {
    Mahasiswa m1 = new Mahasiswa();
    m1.name = "Marsel";
    m1.umur = 20;
    m1.perkenalan();

    Mahasiswa m2 = new Mahasiswa();
    m2.name = "Dhanu";
    m2.umur = 24;
    m2.perkenalan();

    Dosen d1 = new Dosen();
    d1.name = "Pak Made";
    d1.matkul = "PBO";
    d1.mengajar();
  }
}
