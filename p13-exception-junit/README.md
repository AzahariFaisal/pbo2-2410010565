# Tugas 13 - Exception Handling dan Unit Test

Proyek: `p13-exception-junit` (PBO 2, Pertemuan 13)
Nama dan NPM: **Azahari Faisal** / **2410010565**

## 1. Hasil Pengujian

Method `perpanjang(int peminjamanId, LocalDate tanggal)` ditambahkan di `PeminjamanService`
tanpa mengubah file test. Panel **Test Results** menunjukkan **33 test lulus**
(12 `PeminjamanServiceTest` + 17 `ValidatorTest` + 4 `PerpanjanganTest`).

![Test Results 33 test lulus](docs/test-results.png)

## 2. Catatan Hasil Eksperimen Praktikum 6

Setiap eksperimen dilakukan satu per satu, lalu kode dikembalikan seperti semula.

| No | Perubahan | Test yang gagal | Pesan kegagalan | Arti kegagalan |
|----|-----------|-----------------|-----------------|----------------|
| 1 | `DENDA_PER_HARI` menjadi 2000 |Tests run: 12, Failures: 3, Errors: 0, Skipped: 0, Time elapsed: 0.839 s <<< FAILURE! -- in id.ac.uniska.pbo2.siperpus.service.PeminjamanServiceTest
id.ac.uniska.pbo2.siperpus.service.PeminjamanServiceTest.hitungDendaSesuaiHariTerlambat(int, long)[3] -- Time elapsed: 0.024 s <<< FAILURE!
org.opentest4j.AssertionFailedError: expected: <1000> but was: <2000>
	at org.junit.jupiter.api.AssertionFailureBuilder.build(AssertionFailureBuilder.java:151)
	at org.junit.jupiter.api.AssertionFailureBuilder.buildAndThrow(AssertionFailureBuilder.java:132)
	at org.junit.jupiter.api.AssertEquals.failNotEqual(AssertEquals.java:197)
	at org.junit.jupiter.api.AssertEquals.assertEquals(AssertEquals.java:166)
	at org.junit.jupiter.api.AssertEquals.assertEquals(AssertEquals.java:161)
	at org.junit.jupiter.api.Assertions.assertEquals(Assertions.java:632)
	at id.ac.uniska.pbo2.siperpus.service.PeminjamanServiceTest.hitungDendaSesuaiHariTerlambat(PeminjamanServiceTest.java:132)
	at java.base/java.lang.reflect.Method.invoke(Method.java:565)
	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
	at java.base/java.util.stream.ReferencePipeline$3$1.accept(ReferencePipeline.java:214)
	at java.base/java.util.stream.ReferencePipeline$2$1.accept(ReferencePipeline.java:197)
	at java.base/java.util.stream.ReferencePipeline$3$1.accept(ReferencePipeline.java:214)
	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
	at java.base/java.util.stream.ReferencePipeline$3$1.accept(ReferencePipeline.java:214)
	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
	at java.base/java.util.ArrayList$ArrayListSpliterator.forEachRemaining(ArrayList.java:1716)
	at java.base/java.util.stream.ReferencePipeline$Head.forEach(ReferencePipeline.java:803)
	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.accept(ReferencePipeline.java:293)
	at java.base/java.util.ArrayList$ArrayListSpliterator.forEachRemaining(ArrayList.java:1716)
	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:570)
	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.accept(ReferencePipeline.java:293)
	at java.base/java.util.stream.ReferencePipeline$3$1.accept(ReferencePipeline.java:214)
	at java.base/java.util.stream.ReferencePipeline$3$1.accept(ReferencePipeline.java:214)
	at java.base/java.util.stream.ReferencePipeline$3$1.accept(ReferencePipeline.java:214)
	at java.base/java.util.ArrayList$ArrayListSpliterator.forEachRemaining(ArrayList.java:1716)
	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:570)
	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.accept(ReferencePipeline.java:293)
	at java.base/java.util.ArrayList$ArrayListSpliterator.forEachRemaining(ArrayList.java:1716)
	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:570)
	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)

id.ac.uniska.pbo2.siperpus.service.PeminjamanServiceTest.hitungDendaSesuaiHariTerlambat(int, long)[4] -- Time elapsed: 0.008 s <<< FAILURE!
org.opentest4j.AssertionFailedError: expected: <5000> but was: <10000>
	at org.junit.jupiter.api.AssertionFailureBuilder.build(AssertionFailureBuilder.java:151)
	at org.junit.jupiter.api.AssertionFailureBuilder.buildAndThrow(AssertionFailureBuilder.java:132)
	at org.junit.jupiter.api.AssertEquals.failNotEqual(AssertEquals.java:197)
	at org.junit.jupiter.api.AssertEquals.assertEquals(AssertEquals.java:166)
	at org.junit.jupiter.api.AssertEquals.assertEquals(AssertEquals.java:161)
	at org.junit.jupiter.api.Assertions.assertEquals(Assertions.java:632)
	at id.ac.uniska.pbo2.siperpus.service.PeminjamanServiceTest.hitungDendaSesuaiHariTerlambat(PeminjamanServiceTest.java:132)
	at java.base/java.lang.reflect.Method.invoke(Method.java:565)
	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
	at java.base/java.util.stream.ReferencePipeline$3$1.accept(ReferencePipeline.java:214)
	at java.base/java.util.stream.ReferencePipeline$2$1.accept(ReferencePipeline.java:197)
	at java.base/java.util.stream.ReferencePipeline$3$1.accept(ReferencePipeline.java:214)
	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
	at java.base/java.util.stream.ReferencePipeline$3$1.accept(ReferencePipeline.java:214)
	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
	at java.base/java.util.ArrayList$ArrayListSpliterator.forEachRemaining(ArrayList.java:1716)
	at java.base/java.util.stream.ReferencePipeline$Head.forEach(ReferencePipeline.java:803)
	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.accept(ReferencePipeline.java:293)
	at java.base/java.util.ArrayList$ArrayListSpliterator.forEachRemaining(ArrayList.java:1716)
	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:570)
	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.accept(ReferencePipeline.java:293)
	at java.base/java.util.stream.ReferencePipeline$3$1.accept(ReferencePipeline.java:214)
	at java.base/java.util.stream.ReferencePipeline$3$1.accept(ReferencePipeline.java:214)
	at java.base/java.util.stream.ReferencePipeline$3$1.accept(ReferencePipeline.java:214)
	at java.base/java.util.ArrayList$ArrayListSpliterator.forEachRemaining(ArrayList.java:1716)
	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:570)
	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.accept(ReferencePipeline.java:293)
	at java.base/java.util.ArrayList$ArrayListSpliterator.forEachRemaining(ArrayList.java:1716)
	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:570)
	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)

id.ac.uniska.pbo2.siperpus.service.PeminjamanServiceTest.kembaliTerlambatDikenaiDenda -- Time elapsed: 0.047 s <<< FAILURE!
org.opentest4j.AssertionFailedError: expected: <3000> but was: <6000>
	at org.junit.jupiter.api.AssertionFailureBuilder.build(AssertionFailureBuilder.java:151)
	at org.junit.jupiter.api.AssertionFailureBuilder.buildAndThrow(AssertionFailureBuilder.java:132)
	at org.junit.jupiter.api.AssertEquals.failNotEqual(AssertEquals.java:197)
	at org.junit.jupiter.api.AssertEquals.assertEquals(AssertEquals.java:166)
	at org.junit.jupiter.api.AssertEquals.assertEquals(AssertEquals.java:161)
	at org.junit.jupiter.api.Assertions.assertEquals(Assertions.java:632)
	at id.ac.uniska.pbo2.siperpus.service.PeminjamanServiceTest.kembaliTerlambatDikenaiDenda(PeminjamanServiceTest.java:101)
	at java.base/java.lang.reflect.Method.invoke(Method.java:565)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)

Running id.ac.uniska.pbo2.siperpus.service.PerpanjanganTest
Dec 20, 2026 7:22:36 PM id.ac.uniska.pbo2.siperpus.service.PeminjamanService pinjam
INFO: Peminjaman 1: 2410010001 meminjam PBO-001
Dec 20, 2026 7:22:36 PM id.ac.uniska.pbo2.siperpus.service.PeminjamanService perpanjang
INFO: Peminjaman 1 diperpanjang, jatuh tempo baru 2026-12-15
Dec 20, 2026 7:22:36 PM id.ac.uniska.pbo2.siperpus.service.PeminjamanService pinjam
INFO: Peminjaman 1: 2410010001 meminjam PBO-001
Dec 20, 2026 7:22:36 PM id.ac.uniska.pbo2.siperpus.service.PeminjamanService pinjam
INFO: Peminjaman 1: 2410010001 meminjam PBO-001
Dec 20, 2026 7:22:36 PM id.ac.uniska.pbo2.siperpus.service.PeminjamanService perpanjang
INFO: Peminjaman 1 diperpanjang, jatuh tempo baru 2026-12-15
Dec 20, 2026 7:22:36 PM id.ac.uniska.pbo2.siperpus.service.PeminjamanService pinjam
INFO: Peminjaman 1: 2410010001 meminjam PBO-001
Dec 20, 2026 7:22:36 PM id.ac.uniska.pbo2.siperpus.service.PeminjamanService kembalikan
INFO: Peminjaman 1 selesai, denda 0
Tests run: 4, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.104 s -- in id.ac.uniska.pbo2.siperpus.service.PerpanjanganTest
Running id.ac.uniska.pbo2.siperpus.util.ValidatorTest
Tests run: 17, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.368 s -- in id.ac.uniska.pbo2.siperpus.util.ValidatorTest

Results:

Failures: 
  PeminjamanServiceTest.hitungDendaSesuaiHariTerlambat:132 expected: <1000> but was: <2000>
  PeminjamanServiceTest.hitungDendaSesuaiHariTerlambat:132 expected: <5000> but was: <10000>
  PeminjamanServiceTest.kembaliTerlambatDikenaiDenda:101 expected: <3000> but was: <6000>

Tests run: 33, Failures: 3, Errors: 0, Skipped: 0

------------------------------------------------------------------------
BUILD FAILURE
------------------------------------------------------------------------
Total time:  15.643 s
Finished at: 2026-12-20T19:22:38+08:00
------------------------------------------------------------------------
Failed to execute goal org.apache.maven.plugins:maven-surefire-plugin:3.2.5:test (default-test) on project p13-exception-junit: There are test failures.

Please refer to C:\Users\User\Documents\pbo2-2410010565\p13-exception-junit\target\surefire-reports for the individual test results.
Please refer to dump files (if any exist) [date].dump, [date]-jvmRun[N].dump and [date].dumpstream.
-> [Help 1]

To see the full stack trace of the errors, re-run Maven with the -e switch.
Re-run Maven using the -X switch to enable full debug logging.

For more information about the errors and possible solutions, please read the following articles:
[Help 1] http://cwiki.apache.org/confluence/display/MAVEN/MojoFailureException| [ada ketidaksesuaian antara tarif atau rumus denda di PeminjamanService dengan nilai yang ditetapkan dalam PeminjamanServiceTest. Sebanyak 3 dari 33 pengujian gagal, sedangkan 30 lainnya berhasil.] |
| 2 | `Math.max(0, hariTerlambat)` diganti `hariTerlambat` | [ISI dari hasil Anda] | [Tests run: 12, Failures: 1, Errors: 0, Skipped: 0, Time elapsed: 1.013 s <<< FAILURE! -- in id.ac.uniska.pbo2.siperpus.service.PeminjamanServiceTest
id.ac.uniska.pbo2.siperpus.service.PeminjamanServiceTest.hitungDendaSesuaiHariTerlambat(int, long)[1] -- Time elapsed: 0.160 s <<< FAILURE!
org.opentest4j.AssertionFailedError: expected: <0> but was: <-2000>
	at org.junit.jupiter.api.AssertionFailureBuilder.build(AssertionFailureBuilder.java:151)
	at org.junit.jupiter.api.AssertionFailureBuilder.buildAndThrow(AssertionFailureBuilder.java:132)
	at org.junit.jupiter.api.AssertEquals.failNotEqual(AssertEquals.java:197)
	at org.junit.jupiter.api.AssertEquals.assertEquals(AssertEquals.java:166)
	at org.junit.jupiter.api.AssertEquals.assertEquals(AssertEquals.java:161)
	at org.junit.jupiter.api.Assertions.assertEquals(Assertions.java:632)
	at id.ac.uniska.pbo2.siperpus.service.PeminjamanServiceTest.hitungDendaSesuaiHariTerlambat(PeminjamanServiceTest.java:132)
	at java.base/java.lang.reflect.Method.invoke(Method.java:565)
	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
	at java.base/java.util.stream.ReferencePipeline$3$1.accept(ReferencePipeline.java:214)
	at java.base/java.util.stream.ReferencePipeline$2$1.accept(ReferencePipeline.java:197)
	at java.base/java.util.stream.ReferencePipeline$3$1.accept(ReferencePipeline.java:214)
	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
	at java.base/java.util.stream.ReferencePipeline$3$1.accept(ReferencePipeline.java:214)
	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
	at java.base/java.util.ArrayList$ArrayListSpliterator.forEachRemaining(ArrayList.java:1716)
	at java.base/java.util.stream.ReferencePipeline$Head.forEach(ReferencePipeline.java:803)
	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.accept(ReferencePipeline.java:293)
	at java.base/java.util.ArrayList$ArrayListSpliterator.forEachRemaining(ArrayList.java:1716)
	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:570)
	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.accept(ReferencePipeline.java:293)
	at java.base/java.util.stream.ReferencePipeline$3$1.accept(ReferencePipeline.java:214)
	at java.base/java.util.stream.ReferencePipeline$3$1.accept(ReferencePipeline.java:214)
	at java.base/java.util.stream.ReferencePipeline$3$1.accept(ReferencePipeline.java:214)
	at java.base/java.util.ArrayList$ArrayListSpliterator.forEachRemaining(ArrayList.java:1716)
	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:570)
	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.accept(ReferencePipeline.java:293)
	at java.base/java.util.ArrayList$ArrayListSpliterator.forEachRemaining(ArrayList.java:1716)
	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:570)
	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)

Running id.ac.uniska.pbo2.siperpus.service.PerpanjanganTest
Dec 20, 2026 7:30:02 PM id.ac.uniska.pbo2.siperpus.service.PeminjamanService pinjam
INFO: Peminjaman 1: 2410010001 meminjam PBO-001
Dec 20, 2026 7:30:02 PM id.ac.uniska.pbo2.siperpus.service.PeminjamanService perpanjang
INFO: Peminjaman 1 diperpanjang, jatuh tempo baru 2026-12-15
Dec 20, 2026 7:30:02 PM id.ac.uniska.pbo2.siperpus.service.PeminjamanService pinjam
INFO: Peminjaman 1: 2410010001 meminjam PBO-001
Dec 20, 2026 7:30:02 PM id.ac.uniska.pbo2.siperpus.service.PeminjamanService pinjam
INFO: Peminjaman 1: 2410010001 meminjam PBO-001
Dec 20, 2026 7:30:02 PM id.ac.uniska.pbo2.siperpus.service.PeminjamanService perpanjang
INFO: Peminjaman 1 diperpanjang, jatuh tempo baru 2026-12-15
Dec 20, 2026 7:30:02 PM id.ac.uniska.pbo2.siperpus.service.PeminjamanService pinjam
INFO: Peminjaman 1: 2410010001 meminjam PBO-001
Dec 20, 2026 7:30:02 PM id.ac.uniska.pbo2.siperpus.service.PeminjamanService kembalikan
INFO: Peminjaman 1 selesai, denda -3000
Tests run: 4, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.100 s -- in id.ac.uniska.pbo2.siperpus.service.PerpanjanganTest
Running id.ac.uniska.pbo2.siperpus.util.ValidatorTest
Tests run: 17, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.536 s -- in id.ac.uniska.pbo2.siperpus.util.ValidatorTest

Results:

Failures: 
  PeminjamanServiceTest.hitungDendaSesuaiHariTerlambat:132 expected: <0> but was: <-2000>

Tests run: 33, Failures: 1, Errors: 0, Skipped: 0

------------------------------------------------------------------------
BUILD FAILURE
------------------------------------------------------------------------
Total time:  15.429 s
Finished at: 2026-12-20T19:30:04+08:00
------------------------------------------------------------------------
Failed to execute goal org.apache.maven.plugins:maven-surefire-plugin:3.2.5:test (default-test) on project p13-exception-junit: There are test failures.

Please refer to C:\Users\User\Documents\pbo2-2410010565\p13-exception-junit\target\surefire-reports for the individual test results.
Please refer to dump files (if any exist) [date].dump, [date]-jvmRun[N].dump and [date].dumpstream.
-> [Help 1]

To see the full stack trace of the errors, re-run Maven with the -e switch.
Re-run Maven using the -X switch to enable full debug logging.

For more information about the errors and possible solutions, please read the following articles:
[Help 1] http://cwiki.apache.org/confluence/display/MAVEN/MojoFailureException] | [perhitungan selisih tanggal di PeminjamanService belum menangani kondisi pengembalian tepat waktu dengan benar. Pastikan denda tidak pernah negatif, misalnya menggunakan Math.max(0, jumlahHariTerlambat)] |
| 3 | Pemeriksaan `sudahKembali()` di `kembalikan` dijadikan komentar | [ISI dari hasil Anda] | [COMPILATION ERROR : 
-------------------------------------------------------------
id/ac/uniska/pbo2/siperpus/service/PeminjamanService.java:[76,27] <identifier> expected
id/ac/uniska/pbo2/siperpus/service/PeminjamanService.java:[76,46] <identifier> expected
id/ac/uniska/pbo2/siperpus/service/PeminjamanService.java:[78,9] statements not expected outside of methods and initializers
id/ac/uniska/pbo2/siperpus/service/PeminjamanService.java:[81,17] <identifier> expected
id/ac/uniska/pbo2/siperpus/service/PeminjamanService.java:[81,18] illegal start of type
id/ac/uniska/pbo2/siperpus/service/PeminjamanService.java:[82,9] statements not expected outside of methods and initializers
id/ac/uniska/pbo2/siperpus/service/PeminjamanService.java:[89,12] implicitly declared classes are not supported in -source 21
  (use -source 25 or higher to enable implicitly declared classes)
id/ac/uniska/pbo2/siperpus/service/PeminjamanService.java:[124,1] class, interface, enum, or record expected
id/ac/uniska/pbo2/siperpus/service/PeminjamanService.java:[1,1] compact source file should not have package declaration
9 errors 
-------------------------------------------------------------
------------------------------------------------------------------------
BUILD FAILURE
------------------------------------------------------------------------
Total time:  4.732 s
Finished at: 2026-12-20T19:34:42+08:00
------------------------------------------------------------------------
Failed to execute goal org.apache.maven.plugins:maven-compiler-plugin:3.15.0:compile (default-compile) on project p13-exception-junit: Compilation failure: Compilation failure: 
id/ac/uniska/pbo2/siperpus/service/PeminjamanService.java:[76,27] <identifier> expected
id/ac/uniska/pbo2/siperpus/service/PeminjamanService.java:[76,46] <identifier> expected
id/ac/uniska/pbo2/siperpus/service/PeminjamanService.java:[78,9] statements not expected outside of methods and initializers
id/ac/uniska/pbo2/siperpus/service/PeminjamanService.java:[81,17] <identifier> expected
id/ac/uniska/pbo2/siperpus/service/PeminjamanService.java:[81,18] illegal start of type
id/ac/uniska/pbo2/siperpus/service/PeminjamanService.java:[82,9] statements not expected outside of methods and initializers
id/ac/uniska/pbo2/siperpus/service/PeminjamanService.java:[89,12] implicitly declared classes are not supported in -source 21
  (use -source 25 or higher to enable implicitly declared classes)
id/ac/uniska/pbo2/siperpus/service/PeminjamanService.java:[124,1] class, interface, enum, or record expected
id/ac/uniska/pbo2/siperpus/service/PeminjamanService.java:[1,1] compact source file should not have package declaration
-> [Help 1]

To see the full stack trace of the errors, re-run Maven with the -e switch.
Re-run Maven using the -X switch to enable full debug logging.

For more information about the errors and possible solutions, please read the following articles:
[Help 1] http://cwiki.apache.org/confluence/display/MAVEN/MojoFailureException] | [struktur kode Java di PeminjamanService.java rusak] |
| 4 | Anotasi `@BeforeEach` dihapus | [ISI dari hasil Anda] | [java.lang.NullPointerException: Cannot invoke "id.ac.uniska.pbo2.siperpus.dao.memori.BukuDaoMemori.tambah(id.ac.uniska.pbo2.siperpus.model.Buku)" because "this.bukuDao" is null] | [Test yang gagal: 8 test di PeminjamanServiceTest (semua test ber-@Test; 4 data hitungDendaSesuaiHariTerlambat tetap lulus). [SESUAIKAN dengan layar Anda]
] |

## 3. Implementasi `perpanjang`

- Menambah 7 hari pada jatuh tempo.
- Hanya sekali: dianggap sudah diperpanjang jika selisih tanggal pinjam dan jatuh tempo lebih dari 7 hari.
- Ditolak jika sudah melewati jatuh tempo atau sudah dikembalikan.
- Setiap pelanggaran melempar `AturanPeminjamanException` dengan pesan yang jelas.

## 4. Jawaban Pertanyaan Refleksi

1. **Checked vs unchecked.** `AturanPeminjamanException` checked karena stok habis atau batas pinjam adalah kondisi wajar yang harus dipikirkan dan diperbaiki pemanggil (misalnya memberi tahu pengguna). `DataAksesException` unchecked karena kegagalan database jarang dapat diperbaiki di setiap tempat pemanggilan.
2. **Pesan pengguna vs log.** Pesan untuk pengguna memakai bahasa sederhana dan menjelaskan tindakan yang bisa dilakukan. Log untuk programmer memuat detail teknis (kelas, nomor baris, stack trace) untuk penelusuran masalah.
3. **Tanpa MySQL.** Service bergantung pada interface DAO sehingga dapat diuji dengan DAO di memori: cepat, tidak butuh koneksi, dan hasilnya tidak dipengaruhi data lain.
4. **Eksperimen 2.** [ISI sesuai hasil Anda]
5. **Manfaat test lebih dahulu.** Aturan didefinisikan jelas sebelum kode ditulis, target selesai terukur (test lulus), dan perubahan di kemudian hari yang merusak aturan langsung terdeteksi.

## 5. Deklarasi Penggunaan AI

[PILIH SATU DAN SESUAIKAN DENGAN KENYATAAN]

- Saya menggunakan chatgpt untuk membantu memandu saya menggerjakan tugas dan menejlaskan kode yang saya tidak mengert

