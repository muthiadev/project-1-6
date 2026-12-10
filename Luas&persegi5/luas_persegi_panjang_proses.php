<?php

$p = $_POST['panjang'];
$l = $_POST['lebar'];

$luas = $p * $l;

?>
<!DOCTYPE html>
<html lang="id">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Hasil Luas Persegi Panjang</title>
    <style>
        body { font-family: Arial, sans-serif; background: #f2f4f8; display: flex; justify-content: center; padding-top: 60px; }
        .box { background: #fff; padding: 28px 32px; border-radius: 10px; box-shadow: 0 2px 10px rgba(0,0,0,.1); width: 320px; }
        h2 { margin-top: 0; text-align: center; }
        a { display: inline-block; margin-top: 16px; color: #2d6cdf; }
    </style>
</head>
<body>
    <div class="box">
        <h2>Hasil Perhitungan</h2>
        <?php
        echo "Panjang : " . $p . "<br>";
        echo "Lebar : " . $l . "<br>";
        echo "Rumus : panjang x lebar<br>";
        echo "<b>Luas : " . $luas . "</b>";
        ?>
        <br>
        <a href="luas_persegi_panjang.php">&laquo; Hitung lagi</a>
    </div>
</body>
</html>
