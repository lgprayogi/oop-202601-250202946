# Minggu 1: Paradigma Pemrograman dan Setup

## Yang saya kerjakan
Saya menginstall JKD 21, Maven, dan menyiapkan Git, melakukan fork repositori yang disediakan oleh dosen dan mengkloningnya ke laptop saya. Saya mengerjakan tiga pemrograman yang di minta, yaitu fungsional, OOP, dan prosedural. Saya juga mengisi file mahasiswa.properties dengan NIM dan nama saya sebelum mengerjakan ketiga tugas tersebut.

## Keputusan desain
Ketiga gaya pemrograman menghasilkat output yang sama, yaitu "Hello Aset-Pinjam, saya [nama] ([NIM])", agar lebih mudah dalam pengujian. Saya memutuskan untuk menulis kalimat sapaan yang sama pada ketiga gaya pemrograman tersebut. 

## Kendala
Cara menginstall JDK 21 dan Maven, mvn tidak terdeteksi saat pertama kali menjalankan kode.

## Penggunaan AI
- Alat yang dipakai:         
 ChatGPT
- Bagian yang dibantu AI:   
Cara instalasi JDK 21 dan Maven serta cara mengatasi error saat menjalankan kode.
- Prompt utama: 
    ```
    Cara mengatasi error ini saat menjalankan kode java
    PS E:\kuliah\s3\OOP\oop-202601-250202946> cd "e:\kuliah\s3\OOP\oop-202601-250202946\core\src\main\java\id\ac\upb\asetpinjam\minggu01\" ; if ($?) { javac HelloProsedural.java } ; if ($?) { java HelloProsedural }
    javac : The term 'javac' is not recognized as the name of a cmdlet, function, script file, or operable program. Check the spelling of the name, or if a path 
    was included, verify that the path is correct and try again.
    At line:1 char:106+ ... c\main\java\id\ac\upb\asetpinjam\minggu01\" ; if ($?) { javac HelloPr ...+                                                             ~~~~~   + CategoryInfo          : ObjectNotFound: (javac:String) [], CommandNotFoundException+ FullyQualifiedErrorId : CommandNotFoundException
    ```
- Yang saya ubah atau tolak dari saran AI, dan alasannya:     
Saya terima karena berhasil mengatasi error tersebut.
- Satu hal yang saya pahami lebih baik sekarang:   
Pentingnya crosscheck semua tools yang diinstal agar tidak terjadi error saat menjalankan kode.
