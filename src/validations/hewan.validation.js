const { body } = require('express-validator');
const hewanVal = require('../../validations/hewan.validation');
const validate = require('../../middlewares/validate.middleware');

router.post('/', hewanVal.createHewan, validate, hewanController.create);

exports.createHewan = [
  body('nama').trim().escape().notEmpty().withMessage('Nama hewan wajib diisi'),
  body('jenis').trim().escape().notEmpty(),
  body('harga').isNumeric().withMessage('Harga harus berupa angka').custom(val => val > 0),
  body('tanggal_lahir').isDate().withMessage('Format tanggal salah (YYYY-MM-DD)'),
];