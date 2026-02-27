import java.io.FileOutputStream;
import java.io.IOException;

import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Label;
import java.io.FileOutputStream;

import static org.objectweb.asm.Opcodes.*;

public class GenIfElse {

    public static void main(String args[]) throws IOException{
        
        ClassWriter cw=new ClassWriter(ClassWriter.COMPUTE_FRAMES | ClassWriter.COMPUTE_MAXS);
		cw.visit(V11, ACC_PUBLIC+ACC_SUPER, "IfElse", null, "java/lang/Object", null);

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

		// prepare System.out object for printing later
		methodVisitor.visitFieldInsn(Opcodes.GETSTATIC, "java/lang/System", "out", "Ljava/io/PrintStream;");

		// checks if number is odd or even
		methodVisitor.visitIntInsn(Opcodes.BIPUSH, 8);
		methodVisitor.visitIntInsn(Opcodes.BIPUSH, 2);
		methodVisitor.visitInsn(Opcodes.IREM);
		
		Label ifEven = new Label();
		Label endIfEven = new Label();
		
		// if the value on the stack is 0, jump to even code
		methodVisitor.visitJumpInsn(Opcodes.IFEQ, ifEven);
		
		// Print is odd
		methodVisitor.visitLdcInsn("It is odd");
		methodVisitor.visitJumpInsn(Opcodes.GOTO, endIfEven);
		
		// Print is even
		methodVisitor.visitLabel(ifEven);
		methodVisitor.visitLdcInsn("It is even");
		methodVisitor.visitLabel(endIfEven);
		methodVisitor.visitMethodInsn(Opcodes.INVOKEVIRTUAL, "java/io/PrintStream", "println", "(Ljava/lang/String;)V", false);
        
		methodVisitor.visitInsn(Opcodes.RETURN);
		methodVisitor.visitMaxs(0, 0);
		methodVisitor.visitEnd();

		cw.visitEnd();
        
        //save bytecode into disk
		FileOutputStream out=new FileOutputStream("./IfElse.class");
		out.write(cw.toByteArray());
		out.close();
    }
    
}
