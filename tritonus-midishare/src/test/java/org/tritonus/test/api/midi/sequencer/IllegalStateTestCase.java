/*
 *  Copyright (c) 2003 by Matthias Pfisterer
 *
 *   Licensed under the Apache License, Version 2.0 (the "License");
 *   you may not use this file except in compliance with the License.
 *   You may obtain a copy of the License at
 *
 *       http://www.apache.org/licenses/LICENSE-2.0
 *
 *   Unless required by applicable law or agreed to in writing, software
 *   distributed under the License is distributed on an "AS IS" BASIS,
 *   WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *   See the License for the specific language governing permissions and
 *   limitations under the License.
 */

package org.tritonus.test.api.midi.sequencer;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import javax.sound.midi.ControllerEventListener;
import javax.sound.midi.MetaEventListener;
import javax.sound.midi.MetaMessage;
import javax.sound.midi.MidiSystem;
import javax.sound.midi.Sequence;
import javax.sound.midi.Sequencer;
import javax.sound.midi.ShortMessage;

import org.junit.jupiter.api.Assertions;


/**
 * Tests for class javax.sound.midi.MidiMessage.
 */
public class IllegalStateTestCase extends BaseSequencerTestCase {

    @Override
    protected void checkSequencer(Sequencer seq) throws Exception {
        // Sequencer is closed
        checkOpenRequired(seq, false);
        checkOpenNotRequired(seq, false);

        // sequencer open
        seq.open();

        checkOpenRequired(seq, true);
        checkOpenNotRequired(seq, true);

        // clean up
        seq.close();
    }

    private static void checkOpenRequired(Sequencer seq, boolean open) throws Exception {
        boolean expectingException = !open;
        checkMethod(seq, "start()", expectingException, open);
        checkMethod(seq, "stop()", expectingException, open);
        checkMethod(seq, "startRecording()", expectingException, open);
        checkMethod(seq, "stopRecording()", expectingException, open);
    }

    private static void checkOpenNotRequired(Sequencer seq, boolean open) throws Exception {
        boolean expectingException = false;
        checkMethod(seq, "setSequence(Sequence)", expectingException, open);
        checkMethod(seq, "setSequence(InputStream)", expectingException, open);
        checkMethod(seq, "getSequence()", expectingException, open);
        checkMethod(seq, "isRunning()", expectingException, open);
        checkMethod(seq, "isRecording()", expectingException, open);
        checkMethod(seq, "recordEnable()", expectingException, open);
        checkMethod(seq, "recordDisable()", expectingException, open);
        checkMethod(seq, "getTempoInBPM()", expectingException, open);
        checkMethod(seq, "setTempoInBPM()", expectingException, open);
        checkMethod(seq, "getTempoInMPQ()", expectingException, open);
        checkMethod(seq, "setTempoInMPQ()", expectingException, open);
        checkMethod(seq, "setTempoFactor()", expectingException, open);
        checkMethod(seq, "getTempoFactor()", expectingException, open);
        checkMethod(seq, "getTickLength()", expectingException, open);
        checkMethod(seq, "getTickPosition()", expectingException, open);
        checkMethod(seq, "setTickPosition()", expectingException, open);
        checkMethod(seq, "getMicrosecondLength()", expectingException, open);
        checkMethod(seq, "getMicrosecondPosition()", expectingException, open);
        checkMethod(seq, "setMicrosecondPosition()", expectingException, open);
        checkMethod(seq, "setMasterSyncMode()", expectingException, open);
        checkMethod(seq, "getMasterSyncMode()", expectingException, open);
        checkMethod(seq, "getMasterSyncModes()", expectingException, open);
        checkMethod(seq, "setSlaveSyncMode()", expectingException, open);
        checkMethod(seq, "getSlaveSyncMode()", expectingException, open);
        checkMethod(seq, "getSlaveSyncModes()", expectingException, open);
        checkMethod(seq, "setTrackMute()", expectingException, open);
        checkMethod(seq, "getTrackMute()", expectingException, open);
        checkMethod(seq, "setTrackSolo()", expectingException, open);
        checkMethod(seq, "getTrackSolo()", expectingException, open);
        checkMethod(seq, "addMetaEventListener()", expectingException, open);
        checkMethod(seq, "removeMetaEventListener()", expectingException, open);
        checkMethod(seq, "addControllerEventListener()", expectingException, open);
        checkMethod(seq, "removeControllerEventListener()", expectingException, open);
    }

    private static void checkMethod(
            Sequencer seq, String methodName, boolean exceptionExpected, boolean open) throws Exception {
        try {
            switch (methodName) {
                case "start()" -> seq.start();
                case "stop()" -> seq.stop();
                case "startRecording()" -> seq.startRecording();
                case "stopRecording()" -> seq.stopRecording();
                case "setSequence(Sequence)" -> seq.setSequence(createSequence());
                case "setSequence(InputStream)" -> seq.setSequence(createSequenceInputStream());
                case "getSequence()" -> seq.getSequence();
                case "isRunning()" -> seq.isRunning();
                case "isRecording()" -> seq.isRecording();
                case "recordEnable()" -> seq.recordEnable(seq.getSequence().getTracks()[0], -1);
                case "recordDisable()" -> seq.recordDisable(seq.getSequence().getTracks()[0]);
                case "getTempoInBPM()" -> seq.getTempoInBPM();
                case "setTempoInBPM()" -> seq.setTempoInBPM(122);
                case "getTempoInMPQ()" -> seq.getTempoInMPQ();
                case "setTempoInMPQ()" -> seq.setTempoInMPQ(300000);
                case "setTempoFactor()" -> seq.setTempoFactor(2.0F);
                case "getTempoFactor()" -> seq.getTempoFactor();
                case "getTickLength()" -> seq.getTickLength();
                case "getTickPosition()" -> seq.getTickPosition();
                case "setTickPosition()" -> seq.setTickPosition(1);
                case "getMicrosecondLength()" -> seq.getMicrosecondLength();
                case "getMicrosecondPosition()" -> seq.getMicrosecondPosition();
                case "setMicrosecondPosition()" -> seq.setMicrosecondPosition(1);
                case "setMasterSyncMode()" -> seq.setMasterSyncMode(Sequencer.SyncMode.INTERNAL_CLOCK);
                case "getMasterSyncMode()" -> seq.getMasterSyncMode();
                case "getMasterSyncModes()" -> seq.getMasterSyncModes();
                case "setSlaveSyncMode()" -> seq.setSlaveSyncMode(Sequencer.SyncMode.NO_SYNC);
                case "getSlaveSyncMode()" -> seq.getSlaveSyncMode();
                case "getSlaveSyncModes()" -> seq.getSlaveSyncModes();
                case "setTrackMute()" -> seq.setTrackMute(0, true);
                case "getTrackMute()" -> seq.getTrackMute(0);
                case "setTrackSolo()" -> seq.setTrackSolo(0, true);
                case "getTrackSolo()" -> seq.getTrackSolo(0);
                case "addMetaEventListener()" -> seq.addMetaEventListener(new DummyMetaEventListener());
                case "removeMetaEventListener()" -> seq.removeMetaEventListener(new DummyMetaEventListener());
                case "addControllerEventListener()" ->
                        seq.addControllerEventListener(new DummyControllerEventListener(), new int[] {0});
                case "removeControllerEventListener()" ->
                        seq.removeControllerEventListener(new DummyControllerEventListener(), new int[] {0});
                case null, default -> throw new RuntimeException("unknown method name");
            }
            if (exceptionExpected) {
                Assertions.fail(constructErrorMessage(seq, methodName, exceptionExpected, open));
            }
        } catch (IllegalStateException e) {
            if (!exceptionExpected) {
                Assertions.fail(constructErrorMessage(seq, methodName, exceptionExpected, open));
            }
        }
    }

    private static Sequence createSequence() throws Exception {
        Sequence sequence = new Sequence(Sequence.PPQ, 480);
        sequence.createTrack();
        return sequence;
    }

    private static InputStream createSequenceInputStream() throws Exception {
        Sequence sequence = createSequence();
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        MidiSystem.write(sequence, 0, baos);
        byte[] data = baos.toByteArray();
        InputStream inputStream = new ByteArrayInputStream(data);
        return inputStream;
    }

    private static String constructErrorMessage(Sequencer seq,
                                                String methodName,
                                                boolean exceptionExpected,
                                                boolean open) {
        String message = getMessagePrefix(seq) + ": IllegalStateException ";
        message += (exceptionExpected ? "not thrown" : "thrown");
        message += " on " + methodName + " in ";
        message += (open ? "open" : "closed");
        message += " state";
        return message;
    }

    private static class DummyMetaEventListener implements MetaEventListener {

        @Override
        public void meta(MetaMessage meta) {
            // DO NOTHING
        }
    }

    private static class DummyControllerEventListener implements ControllerEventListener {

        @Override
        public void controlChange(ShortMessage event) {
            // DO NOTHING
        }
    }
}
