import java.io.FileOutputStream;
import java.io.IOException;

import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Label;
import java.io.FileOutputStream;

import static org.objectweb.asm.Opcodes.*;

public class GenNegTest {

    public static void main(String args[]) throws IOException{
        
        ClassWriter cw=new ClassWriter(ClassWriter.COMPUTE_FRAMES | ClassWriter.COMPUTE_MAXS);
		cw.visit(V11, ACC_PUBLIC+ACC_SUPER, "NegTest", null, "java/lang/Object", null);

        //Create the class
		{
			MethodVisitor mv=cw.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
			mv.visitCode();
			mv.visitVarInsn(ALOAD, 0); //load the first local variable: this
			mv.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V",false);
			mv.visitInsn(RETURN);
			mv.visitMaxs(0,0);
			mv.visitEnd();
		}
        
        MethodVisitor methodVisitor=cw.visitMethod(ACC_PUBLIC+ACC_STATIC, "main", "([Ljava/lang/String;)V", null, null);
        methodVisitor.visitCode();
		
		// get the integer
		methodVisitor.visitTypeInsn(Opcodes.NEW, "java/util/Scanner");
		methodVisitor.visitInsn(Opcodes.DUP);
		methodVisitor.visitFieldInsn(Opcodes.GETSTATIC, "java/lang/System", "in", "Ljava/io/InputStream;");
		methodVisitor.visitMethodInsn(Opcodes.INVOKESPECIAL, "java/util/Scanner", "<init>", "(Ljava/io/InputStream;)V", false);
		methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, "java/util/Scanner", "nextInt", "()I", false);
		Label neg = new Label();
		Label endIf = new Label();
		// this will compare the int at the top of the stack against zero
		methodVisitor.visitJumpInsn(Opcodes.IFLT, neg);
		// it is positive
		methodVisitor.visitLdcInsn("Positive");
		methodVisitor.visitJumpInsn(Opcodes.GOTO, endIf);
		// it is less
		methodVisitor.visitLabel(neg);
		methodVisitor.visitLdcInsn("Negative");
		// end if
		methodVisitor.visitLabel(endIf);
		// print our result
        methodVisitor.visitFieldInsn(Opcodes.GETSTATIC, "java/lang/System", "out", "Ljava/io/PrintStream;");
        methodVisitor.visitInsn(Opcodes.SWAP);
        methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, "java/io/PrintStream",  "println", "(Ljava/lang/String;)V", false);
        
		methodVisitor.visitInsn(Opcodes.RETURN);
		methodVisitor.visitMaxs(0, 0);
		methodVisitor.visitEnd();

		cw.visitEnd();
        
        //save bytecode into disk
		FileOutputStream out=new FileOutputStream("./NegTest.class");
		out.write(cw.toByteArray());
		out.close();
    }
    
}
