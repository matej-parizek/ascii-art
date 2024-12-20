# ASCII Art Generator

![pipeline status](https://gitlab.fit.cvut.cz/parizmat/asciiart/badges/master/pipeline.svg)

The ASCII Art Generator is designed to convert images into ASCII art representations. This project allows users to apply various transformations and filters to the images and output the results either to the console or to a file. For detailed project specifications and guidelines, visit the [course project page](https://courses.fit.cvut.cz/BI-OOP/projects/ASCII-art.html).

## Support Ascii Art Schemas

  - `default-linear`
  - `default-nonlinear`
  - `numeric-linear`
  - `numeric-nonlinear`

## Installation

git clone https://gitlab.fit.cvut.cz/parizmat/asciiart.git

## Run

```bash
run --image "../images/test-image.jpg" --rotate +90 --scale 0.25 --invert --output-console
```


```bash
run --image "img_4.png" --rotate +90 --invert --output-file "../outputs/output.txt" --output-console --table "default-linear"
```
