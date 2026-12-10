<!DOCTYPE html>
<html lang="id">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Menghitung Luas Persegi Panjang</title>
    <style>
        body { font-family: Arial, sans-serif; background: #f2f4f8; display: flex; justify-content: center; padding-top: 60px; }
        .box { background: #fff; padding: 28px 32px; border-radius: 10px; box-shadow: 0 2px 10px rgba(0,0,0,.1); width: 320px; }
        h2 { margin-top: 0; text-align: center; }
        label { display: block; margin: 12px 0 4px; }
        input[type=number] { width: 100%; padding: 8px; box-sizing: border-box; }
        button { margin-top: 18px; width: 100%; padding: 10px; background: #2d6cdf; color: #fff; border: 0; border-radius: 6px; cursor: pointer; font-size: 15px; }
        button:hover { background: #1f55b8; }
    </style>
</head>
<body>
    <div class="box">
        <h2>Luas Persegi Panjang</h2>
        <form action="luas_persegi_panjang_proses.php" method="POST">
            <label for="panjang">Panjang</label>
            <input type="number" name="panjang" id="panjang" step="any" required>

            <label for="lebar">Lebar</label>
            <input type="number" name="lebar" id="lebar" step="any" required>

            <button type="submit">Hitung</button>
        </form>
    </div>
</body>
</html>
