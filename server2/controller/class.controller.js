import { getAllClasses, getClassById } from "../db/tables/class.js";

export const getClasses = async (_, res) => {
  try {
    const classes = await getAllClasses();
    res.status(200).json(classes);
  } catch (error) {
    console.log(error);
    res.status(500).json({ error });
  }
};

export const getClass = async (req, res) => {
  try {
    const id = Number(req.params.id);
    if (isNaN(id)) {
      return res.status(400).json({ message: 'Invalid class ID' });
    }

    const class_ = await getClassById(id);
    if (!class_ || class_.length === 0) {
      return res.status(404).json({ message: 'Class not found' });
    }

    res.status(200).json(class_);
  } catch (error) {
    console.log(error);
    res.status(500).json({ error });
  }
};
