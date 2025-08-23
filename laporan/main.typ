#set text(font: "Tinos")
#show raw.where(lang: none): raw => {
  text(font: "JetBrains Mono", raw.text)
}

#include "cover.typ"

#pagebreak()
#align(center)[
  #outline(title: text("Daftar Isi"), indent: auto)
]
#pagebreak()

// Content

#show heading.where(level: 1): it => {
  return align(
    center,
    text(
      size: 18pt,
      it.body,
    ),
  )
}

#show heading.where(level: 2): it => {
  return align(
    left,
    text(size: 14pt, it.body),
  )
}

#set par(justify: true)

= Penyelesaian Soal
== Soal 1

Diberikan bilangan bulat masukan, Anda harus menentukan tipe data primitif mana yang mampu
menyimpan masukan tersebut dengan benar.

#figure(image("media/soal_1.png"), caption: "Output Program")

Masalah yang terjadi didalam program ini adalah bagaimana cara program dapat menerima input value lebih besar daripada `long`. 

Untuk menginputkan value angka lebih besar daripada `long`. Kita dapat menggunakan tipe data `BigInteger`.

#pagebreak()
== Soal 2

Apa perbedaan dari declarasi konstan pada 2 progam dibawah.

#raw(read("data/soal2.java"), lang: "java")

Jika dijalankan, outpunya akan seperti dibawah ini

#figure(image("media/soal_2.png"), caption: "Output program 2")

Jika kita lihat, kedua progam memiliki output yang sama. 

Yang membedakan 2 program tersebut adalah. Konstan pada class `Constant2` dapat dipanggil di class lain karena memiliki keyword `public static`. Sedangkan pada class `Constant`, Konstan tersebut hanya hidup dalam scope main method di class `Constant`. Sehingga tidak dapat langsung dipanggil di class lain

#pagebreak()
== Soal 3

Perhatika baris program dibawah ini. Apa yang terjadi pada nilai variable nx dan kenapa memerlukan casting (int).

#raw(read("data/soal3.java"), lang: "java")

Setelah program dimodifikasi unutk memberikan output. nilai nx. Jika jalankan outputnya akan seperti berikut

#figure(image("media/soal_3.png"))

dapat dilihat bahwa `Math.round()` merupakan fungsi untuk membulatkan nilai desimal ke bilangan bulat terdekat. Diperlukannya casting menuju `int` karena fungsi `Math.round(x)` mengembalikan nilai bertipe `long` 

#figure([
  #raw("public static long round(double a);", lang: "java")
], caption: "Signature method round pada class Math")


#pagebreak()
== Soal 4

Jelaskan ouptut nilai variable b dan apa yang berubah dari variable d menjadi variable b pada program dibawah ini.

#raw(read("data/soal4.java"), lang: "java")


#figure(image("media/soal_4.png"))

Output dari nilai variable b adalah 10. 

Casting dari tipe data desimal (`float, double`) menjadi tipe data integer (`long, int, short, byte`) Akan menghilangkan nilai dibelakang koma. Sama halnya dengan fungsi `Math.floor()`.

Casting ke tipe data bertipe sama dengan ukuran berbeda berpotensi menghilangkan informasi jika cast ke tipe data target ukurannya lebih kecil daripada tipe data awal.

Dalam kasus ini tidak terjadi karena value `10` dapat dimasukan ke tipe data `byte`. 

#pagebreak()
== Soal 5

Buat program dengan ketentuan berikut

```
Given two strings of lowercase English letters, A and B, perform the following operations:
1. Sum the lengths of A and B.
2. Determine if A is lexicographically larger than B (i.e: does B come before A in the
dictionary?)
3. Capitalize the first letter in A and B and print them on a single line, separated by a
space.
```

Output program yang telah dibuat adalah sebagai berikut

#figure(image("media/soal_5.png"))

Masalah yang mungkin terjadi adalah saat membuat uppercase kata pertama.

Cara yang saya gunakan adalah dengan menggunakan method `substring` untuk mengambil huruf pertama, lalu membuatnya uppercase menggunakan method `toUpperCase()`


#pagebreak()

