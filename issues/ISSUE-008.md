# Issue #8: Format rupiah salah: Rp1.005 tampil Rp1.5

Pelapor: @hendra-l
Status: open

`Money.format(1005)` menghasilkan `Rp1.5`. `Money.format(1000000)` menghasilkan
`Rp1.0.0`. Nilai tanpa nol di tengah (mis. 1500) tampil benar, makanya
tidak ketahuan di struk contoh.

OS: Windows 11, JDK 17.
