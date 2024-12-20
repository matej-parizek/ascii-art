package error

import persistence.command.Command

class EmptyImageException extends RuntimeException("Image cannot have zero pixels!")
class UnsupportedTableChar(table: String) extends RuntimeException(s"Only allows $table char tables'!")
class DirectoryNotFoundException extends RuntimeException("Directory not found!")
class UnsupportedScaleException(val scale: String) extends RuntimeException(s"Unsupported scale: $scale, Sry not implemented yet.")
class UnsupportedDegreeException(val degree: String) extends RuntimeException(s"Unsupported degree: $degree, Sry not implemented yet.")
class ImportException(val value: String) extends RuntimeException(s"Too many values provided for $value!")
class UnsupportedTypeException(allowed: String) extends RuntimeException(s"Unsupported type, only allows $allowed") 
class UnsupportedAsciiTableOpinionException(name: String) extends RuntimeException(s"Table $name is not exist!") 
class FlipCommandException(value: String) extends RuntimeException(s"Flip param value can only be 'x','y','d', but $value is not allowed!")