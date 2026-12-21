package app.miaw
fun planSegments(size:Long,parts:Int):List<LongRange> {
 require(size>0 && parts>0); val count=minOf(parts.toLong(),size); val base=size/count; val extra=size%count; var start=0L
 return (0 until count).map { i -> val length=base+if(i<extra) 1 else 0; (start until start+length).also { start+=length } }
}